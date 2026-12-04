package com.strfms.service;

public interface FeeCalculator {
    double calculateFee(double baseFee, int months);
    double calculateFee(double baseFee, int months, double discountPercent);
}