package com.strfms.service;

public class StandardFeeCalculator implements FeeCalculator {
    @Override
    public double calculateFee(double baseFee, int months) {
        return baseFee * months;
    }

    @Override
    public double calculateFee(double baseFee, int months, double discountPercent) {
        double gross = baseFee * months;
        return gross - (gross * (discountPercent / 100.0));
    }
}