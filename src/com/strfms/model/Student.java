package com.strfms.model;

public class Student extends Person {
    private String grade;
    private String routeId;
    private String stopName;
    private double totalFee;
    private double paidFee;

    public Student(String id, String name, String contactNo, String grade, String routeId, String stopName, double totalFee) {
        super(id, name, contactNo);
        this.grade = grade;
        this.routeId = routeId;
        this.stopName = stopName;
        this.totalFee = totalFee;
        this.paidFee = 0.0;
    }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public String getRouteId() { return routeId; }
    public void setRouteId(String routeId) { this.routeId = routeId; }

    public String getStopName() { return stopName; }
    public void setStopName(String stopName) { this.stopName = stopName; }

    public double getTotalFee() { return totalFee; }
    public void setTotalFee(double totalFee) { this.totalFee = totalFee; }

    public double getPaidFee() { return paidFee; }
    public void setPaidFee(double paidFee) { this.paidFee = paidFee; }

    public double getDueFee() {
        return totalFee - paidFee;
    }

    @Override
    public String getRoleDetails() {
        return "Student | Class: " + grade + " | Route: " + routeId + " | Stop: " + stopName;
    }
}