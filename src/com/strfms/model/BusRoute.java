package com.strfms.model;

import java.io.Serializable;
import java.util.List;

public class BusRoute implements Serializable {
    private String routeId;
    private String routeName;
    private String busNumber;
    private String driverName;
    private int capacity;
    private int occupiedSeats;
    private double baseMonthlyFee;
    private List<String> stops;

    public BusRoute(String routeId, String routeName, String busNumber, String driverName, int capacity, double baseMonthlyFee, List<String> stops) {
        this.routeId = routeId;
        this.routeName = routeName;
        this.busNumber = busNumber;
        this.driverName = driverName;
        this.capacity = capacity;
        this.occupiedSeats = 0;
        this.baseMonthlyFee = baseMonthlyFee;
        this.stops = stops;
    }

    public String getRouteId() { return routeId; }
    public String getRouteName() { return routeName; }
    public String getBusNumber() { return busNumber; }
    public String getDriverName() { return driverName; }
    public int getCapacity() { return capacity; }
    public int getOccupiedSeats() { return occupiedSeats; }
    public void setOccupiedSeats(int occupiedSeats) { this.occupiedSeats = occupiedSeats; }
    public double getBaseMonthlyFee() { return baseMonthlyFee; }
    public List<String> getStops() { return stops; }

    public int getAvailableSeats() {
        return capacity - occupiedSeats;
    }

    @Override
    public String toString() {
        return routeId + ": " + routeName + " [" + busNumber + "]";
    }
}