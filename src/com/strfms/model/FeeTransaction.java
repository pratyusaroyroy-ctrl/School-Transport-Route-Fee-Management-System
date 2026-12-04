package com.strfms.model;

import java.io.Serializable;
import java.time.LocalDate;

public class FeeTransaction implements Serializable {
    private String receiptId;
    private String studentId;
    private double amountPaid;
    private String paymentMode;
    private LocalDate paymentDate;

    public FeeTransaction(String receiptId, String studentId, double amountPaid, String paymentMode, LocalDate paymentDate) {
        this.receiptId = receiptId;
        this.studentId = studentId;
        this.amountPaid = amountPaid;
        this.paymentMode = paymentMode;
        this.paymentDate = paymentDate;
    }

    public String getReceiptId() { return receiptId; }
    public String getStudentId() { return studentId; }
    public double getAmountPaid() { return amountPaid; }
    public String getPaymentMode() { return paymentMode; }
    public LocalDate getPaymentDate() { return paymentDate; }
}