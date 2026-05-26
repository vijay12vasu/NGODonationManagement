package com.wipro.ndms.entity;

public class Donation {

    private String donationId;
    private String donorId;
    private double amount;
    private String date;
    private String purpose;

    public Donation(String donationId,
                    String donorId,
                    double amount,
                    String date,
                    String purpose) {

        this.donationId = donationId;
        this.donorId = donorId;
        this.amount = amount;
        this.date = date;
        this.purpose = purpose;
    }

    public String getDonationId() {
        return donationId;
    }

    public String getDonorId() {
        return donorId;
    }

    public double getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }

    public String getPurpose() {
        return purpose;
    }
}