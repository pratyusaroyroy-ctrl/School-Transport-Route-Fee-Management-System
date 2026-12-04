package com.strfms.dao;

import com.strfms.model.BusRoute;
import com.strfms.model.FeeTransaction;
import com.strfms.model.Student;
import java.io.*;
import java.util.*;

public class DataStore {
    private static final String DATA_FILE = "transport_records.dat";
    private Map<String, BusRoute> routes = new LinkedHashMap<>();
    private Map<String, Student> students = new LinkedHashMap<>();
    private List<FeeTransaction> transactions = new ArrayList<>();

    public DataStore() {
        loadData();
        if (routes.isEmpty()) {
            seedDefaultRoutes();
        }
    }

    private void seedDefaultRoutes() {
        routes.put("R101", new BusRoute("R101", "Tollygunge - Gariahat", "WB-04-E-4512", "Ramesh Das", 40, 1200.0,
                Arrays.asList("Tollygunge Metro", "Rashbehari", "Gariahat Crossing", "Ballygunge Phari")));
        routes.put("R102", new BusRoute("R102", "Behala - New Alipore", "WB-04-E-7821", "Subhash Roy", 35, 1100.0,
                Arrays.asList("Behala Chowrasta", "Taratala", "New Alipore Block M", "Chetla")));
        routes.put("R103", new BusRoute("R103", "Salt Lake - Ultadanga", "WB-04-F-1109", "Biplab Sen", 45, 1400.0,
                Arrays.asList("Karunamoyee", "City Centre 1", "PNB More", "Ultadanga Station")));
        saveData();
    }

    public Map<String, BusRoute> getRoutes() { return routes; }
    public Map<String, Student> getStudents() { return students; }
    public List<FeeTransaction> getTransactions() { return transactions; }

    @SuppressWarnings("unchecked")
    public void loadData() {
        File file = new File(DATA_FILE);
        if (!file.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            routes = (Map<String, BusRoute>) ois.readObject();
            students = (Map<String, Student>) ois.readObject();
            transactions = (List<FeeTransaction>) ois.readObject();
        } catch (Exception e) {
            System.err.println("Could not read saved data: " + e.getMessage());
        }
    }

    public void saveData() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(routes);
            oos.writeObject(students);
            oos.writeObject(transactions);
        } catch (IOException e) {
            System.err.println("Failed to save data: " + e.getMessage());
        }
    }
}
