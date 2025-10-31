package com.pluralsight.Classes;

public class LeaseContract extends Contract {
    double expectedEndingValue;
    double leaseFee;

    public LeaseContract(String date, String customerName, String customerEmail, Vehicle vehicleSold, double totalPrice,
                         double monthlyPayment, double expectedEndingValue, double leaseFee) {
        super(date, customerName, customerEmail, vehicleSold, totalPrice, monthlyPayment);
        this.expectedEndingValue = expectedEndingValue;
        this.leaseFee = leaseFee;
    }

    public double getExpectedEndingValue() {
        return vehicleSold.getPrice() * 0.50;
    }

    public void setExpectedEndingValue(double expectedEndingValue) {
        this.expectedEndingValue = expectedEndingValue;
    }

    public double getLeaseFee() {
        return vehicleSold.getPrice()*0.07;
    }

    public void setLeaseFee(double leaseFee) {
        this.leaseFee = leaseFee;
    }

    @Override
    public double getTotalPrice(){
        return getVehicleSold().getPrice() + leaseFee;
    }
    @Override
    public double getMonthlyPayment(){
        double price = getVehicleSold().getPrice();
        double interstRate = 0.04;
        int months = 36;

        double monthlyInterest = interstRate/12;

        double monthlyPayment = (price * monthlyInterest)/ (1 - Math.pow(1 + monthlyInterest, - months));
        return monthlyPayment;


    }

    //@Override
    //    public String toString() {
    //        return String.format(
    //                "Vin: %d | Year: %d | Make: %s | Model: %s | VehicleType: %s | Color: %s | Odometer: %d | Price: $%.2f",
    //                vin, year, make, model, vehicleType, color, odometer, price);
    //    }

//
//    @Override
//    public  String toString(){
//        return String.format("Lease: |")
//    }

}
