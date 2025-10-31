package com.pluralsight.Classes;

import java.io.*;

public class DealershipFileManager {
    public Dealership getDealership() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("src/main/resources/inventory.csv"));

            String dealershipInformation  = bufferedReader.readLine();
            String[] dealershipsplit = dealershipInformation.split("\\|");
            String name = dealershipsplit[0];
            String address = dealershipsplit[1];
            String phone = dealershipsplit [2];

            Dealership dealership = new Dealership(name,address,phone);
            String line;

            while ((line = bufferedReader.readLine()) != null) {
                String[] divide = line.split("\\|");
                int vin = Integer.parseInt(divide[0]);
                int year = Integer.parseInt(divide[1]);
                String make = divide[2];
                String model = divide[3];
                String vehicletype = divide [4];
                String color = divide [5];
                int odometer = Integer.parseInt(divide[6]);
                float price = Float.parseFloat(divide[7]);


                Vehicle vehicle = new Vehicle(vin, year, odometer, make, model, vehicletype, color, price);
                dealership.addVehicle(vehicle);
            }
            return dealership;
        }catch (IOException e ){
            e.printStackTrace();
            return null;
        }
    }

    public static void saveDealership(Dealership dealership) {
        try {
            BufferedWriter bufWriter = new BufferedWriter(new FileWriter("src/main/resources/inventory.csv", false));
            bufWriter.write(String.format("%s|%s|s", dealership.getName(), dealership.getAddress(), dealership.getPhone()));
            bufWriter.newLine();

            for (Vehicle v: dealership.getAllVehicles()) {
                bufWriter.write(String.format("%d|%d|%s|%s|%s|%s|%d|%.2f", v.getVin(), v.getYear(), v.getMake(), v.getModel(), v.getVehicleType(), v.getColor(), v.getOdometer(), v.getPrice()));
                bufWriter.newLine();
            }

            bufWriter.close(); //Saves file
        } catch(IOException e) {
            e.printStackTrace();
        }
    }
}
