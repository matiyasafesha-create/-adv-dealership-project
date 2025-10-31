package com.pluralsight.Classes;

public class SalesContract extends Contract {
    double salesTaxAmount;
    double recordingFee;
    double processingFee;
    boolean financeOption;

    public SalesContract(String date, String customerName, String customerEmail, Vehicle vehicleSold, double totalPrice,
                         double monthlyPayment, double salesTaxAmount, double recordingFee, double processingFee, boolean financeOption) {
        super(date, customerName, customerEmail, vehicleSold, totalPrice, monthlyPayment);

        this.salesTaxAmount = salesTaxAmount;
        this.recordingFee = recordingFee;
        this.processingFee = processingFee;
        this.financeOption = financeOption;
    }

    public boolean isFinanceOption() {
        return financeOption;
    }

    public void setFinanceOption(boolean financeOption) {
        this.financeOption = financeOption;
    }

    public double getProcessingFee() {
        if(getVehicleSold().getPrice() < 10000){
            return 295.00;
        }else {
            return 495.00;
        }
    }

    public void setProcessingFee(double processingFee) {
        this.processingFee = processingFee;
    }

    public double getRecordingFee() {
        return recordingFee = 100;
    }

    public void setRecordingFee(double recordingFee) {
        this.recordingFee = recordingFee;
    }

    public double getSalesTaxAmount() {
        return vehicleSold.getPrice() * 0.05;
    }

    public void setSalesTaxAmount(double salesTaxAmount) {
        this.salesTaxAmount = salesTaxAmount;
    }
    @Override
    public double getTotalPrice(){
        return getVehicleSold().getPrice() + salesTaxAmount + recordingFee + processingFee;
    }

    @Override
    public double getMonthlyPayment(){
        if(! financeOption){
            return 0.0;
        }
        double price = getTotalPrice();
        double interestRate;
        int months;

        if(price >= 10000){
            interestRate = 0.0425;
            months = 48;
        }else {
            interestRate = 0.0525;
            months =24;
        }

        double monthlyPayment = interestRate / 12;
        return (price * monthlyPayment )/(1 - Math.pow(1 + monthlyPayment, - months));



    }

}
