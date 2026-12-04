package com.strfms.service;

import com.strfms.dao.DataStore;
import com.strfms.exception.TransportException;
import com.strfms.model.BusRoute;
import com.strfms.model.FeeTransaction;
import com.strfms.model.Student;
import java.time.LocalDate;
import java.util.*;

public class TransportManager {
    private DataStore store;
    private FeeCalculator feeCalculator;

    public TransportManager() {
        this.store = new DataStore();
        this.feeCalculator = new StandardFeeCalculator();
    }

    public void addRoute(String id, String name, String busNo, String driver, int cap, double fee, List<String> stops) throws TransportException {
        if (id.isEmpty() || name.isEmpty() || busNo.isEmpty()) {
            throw new TransportException("Route ID, Name, and Bus Number cannot be blank.");
        }
        if (store.getRoutes().containsKey(id)) {
            throw new TransportException("Route ID " + id + " already exists.");
        }
        if (cap <= 0 || fee <= 0) {
            throw new TransportException("Capacity and monthly fee must be positive numbers.");
        }
        BusRoute route = new BusRoute(id, name, busNo, driver, cap, fee, stops);
        store.getRoutes().put(id, route);
        store.saveData();
    }

    public void registerStudent(String id, String name, String phone, String grade, String routeId, String stop, int months, double discount) throws TransportException {
        if (id.isEmpty() || name.isEmpty()) {
            throw new TransportException("Student ID and Name are mandatory.");
        }
        if (!phone.matches("\\d{10}")) {
            throw new TransportException("Contact number must be exactly 10 digits.");
        }
        if (store.getStudents().containsKey(id)) {
            throw new TransportException("Student ID " + id + " is already registered.");
        }
        BusRoute route = store.getRoutes().get(routeId);
        if (route == null) {
            throw new TransportException("Selected route does not exist.");
        }
        if (route.getAvailableSeats() <= 0) {
            throw new TransportException("No vacant seats left on route " + routeId);
        }
        double totalFee = feeCalculator.calculateFee(route.getBaseMonthlyFee(), months, discount);
        Student s = new Student(id, name, phone, grade, routeId, stop, totalFee);
        store.getStudents().put(id, s);
        route.setOccupiedSeats(route.getOccupiedSeats() + 1);
        store.saveData();
    }

    public FeeTransaction recordPayment(String studentId, double amount, String mode) throws TransportException {
        Student s = store.getStudents().get(studentId);
        if (s == null) {
            throw new TransportException("Student ID not found.");
        }
        if (amount <= 0) {
            throw new TransportException("Payment amount must be greater than zero.");
        }
        if (amount > s.getDueFee()) {
            throw new TransportException("Payment exceeds pending due balance of Rs. " + s.getDueFee());
        }
        s.setPaidFee(s.getPaidFee() + amount);
        String receiptId = "RCP-" + (1000 + store.getTransactions().size() + 1);
        FeeTransaction tx = new FeeTransaction(receiptId, studentId, amount, mode, LocalDate.now());
        store.getTransactions().add(tx);
        store.saveData();
        return tx;
    }

    public void removeStudent(String studentId) throws TransportException {
        Student s = store.getStudents().remove(studentId);
        if (s == null) {
            throw new TransportException("Student record not found.");
        }
        BusRoute route = store.getRoutes().get(s.getRouteId());
        if (route != null && route.getOccupiedSeats() > 0) {
            route.setOccupiedSeats(route.getOccupiedSeats() - 1);
        }
        store.saveData();
    }

    public Collection<BusRoute> getAllRoutes() { return store.getRoutes().values(); }
    public Collection<Student> getAllStudents() { return store.getStudents().values(); }
    public List<FeeTransaction> getAllTransactions() { return store.getTransactions(); }
}