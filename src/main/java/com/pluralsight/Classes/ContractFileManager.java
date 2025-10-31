package com.pluralsight.Classes;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class ContractFileManager {

    public void saveContract(Contract contract) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("src/main/resources/Contracts.csv", true));
            String line = "";

            if (contract instanceof SalesContract) {
                SalesContract sales = (SalesContract) contract;

                line = "SALE|" +
                        sales.getDate() + "|" +
                        sales.getCustomerName() + "|" +
                        sales.getCustomerEmail() + "|" +
                        sales.getVehicleSold().getVin() + "|" +
                        sales.getVehicleSold().getYear() + "|" +
                        sales.getVehicleSold().getMake() + "|" +
                        sales.getVehicleSold().getModel() + "|" +
                        sales.getVehicleSold().getVehicleType() + "|" +
                        sales.getVehicleSold().getColor() + "|" +
                        sales.getVehicleSold().getOdometer() + "|" +
                        sales.getVehicleSold().getPrice() + "|" +
                        sales.getSalesTaxAmount() + "|" +
                        sales.getRecordingFee() + "|" +
                        sales.getProcessingFee() + "|" +
                        sales.getTotalPrice() + "|" +
                        (sales.isFinanceOption() ? "YES" : "NO") + "|" +
                        sales.getMonthlyPayment();


            } else if (contract instanceof LeaseContract) {
                LeaseContract lease = (LeaseContract) contract;

                line = "LEASE|" +
                        lease.getDate() + "|" +
                        lease.getCustomerName() + "|" +
                        lease.getCustomerEmail() + "|" +
                        lease.getVehicleSold().getVin() + "|" +
                        lease.getVehicleSold().getYear() + "|" +
                        lease.getVehicleSold().getMake() + "|" +
                        lease.getVehicleSold().getModel() + "|" +
                        lease.getVehicleSold().getVehicleType() + "|" +
                        lease.getVehicleSold().getColor() + "|" +
                        lease.getVehicleSold().getOdometer() + "|" +
                        lease.getVehicleSold().getPrice() + "|" +
                        lease.getExpectedEndingValue() + "|" +
                        lease.getLeaseFee() + "|" +
                        lease.getTotalPrice() + "|" +
                        lease.getMonthlyPayment();
            }

            writer.write(line);
            writer.newLine();
            writer.close();

            System.out.println("Contract Saved Successfully.");

        } catch (IOException e) {
            System.out.println(" Error Saving File: " + e.getMessage());
        }
    }
}
