package com.pluralsight.Classes;

import java.util.ArrayList;
import java.util.Scanner;

public class UserInterface {
    private Dealership dealership;
    private final Scanner scanner = new Scanner(System.in);
    public void display(){
        init();
        while(true) {
            clearScreen();
            displayMenu();
            System.out.print("Please Enter Your Choice?: ");
            int userchoice = scanner.nextInt();

            switch (userchoice) {
                case 1:
                    processAllVehiclesRequest();
                    break;
                case 2:
                    processGetByPriceRequest();
                    break;

                case 3:
                    filterByMakeAndModel();
                    break;

                case 4:
                    filterByYearRange();
                    break;
                case 5:
                    filterByColor();
                    break;
                case 6:
                    vehiclesByMileRange();
                    break;
                case 7:
                    vehiclesByType();
                    break;
                case 8:
                    processAddVehicleRequest();
                    break;

                case 9:
                    processRemoveVehicleRequest();
                    break;
                case 10:
                    sellOrLease();

                case 99:
                    exit();
                    break;
            }

        }

    }

    private void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
        for (int i = 0; i < 5; i++) {
            System.out.println();
        }

    }



    private void init(){
        DealershipFileManager dealershipFileManager = new DealershipFileManager();
        this.dealership = dealershipFileManager.getDealership();

    }

    private void displayAllVehicles(ArrayList<Vehicle> vehicles ){
        for(Vehicle vehicle :vehicles ){
            System.out.println(vehicle);
        }
    }

    private void processAllVehiclesRequest() {
        ArrayList<Vehicle> vehicles = dealership.getAllVehicles();
        displayAllVehicles(vehicles);
    }

    private void processGetByPriceRequest() {
        System.out.print("Enter minimum price: ");
        double min = scanner.nextDouble();

        System.out.print("Enter maximum price: ");
        double max = scanner.nextDouble();

        ArrayList<Vehicle> results = new ArrayList<>();

        for (Vehicle v : dealership.getAllVehicles()) {
            if (v.getPrice() >= min && v.getPrice() <= max) {
                results.add(v);
            }
        }


        if (results.isEmpty()) {
            System.out.println(" No vehicles found in that price range.");
        } else {
            System.out.println("\n Vehicles Found Between $" + min + " and $" + max + ":");
            displayAllVehicles(results);
        }
    }

    public void filterByMakeAndModel(){
        scanner.nextLine();
        System.out.print("WHat is the Make:");
        String usermake = scanner.nextLine().toLowerCase().trim();



        System.out.print("What is the Model:");
        String usermodel = scanner.nextLine().toLowerCase().trim();

        ArrayList<Vehicle> results = new ArrayList<>();
        for(Vehicle v : dealership.getAllVehicles()) {
            if (v.getMake().toLowerCase().contains(usermake) || (v.getModel().toLowerCase().contains(usermodel))) {
                results.add(v);
            }
        }
        if(results.isEmpty()){
            System.out.println("No Vehicle Matches your Search Please Try Again! ");
        }else {
            System.out.println("========= Here Are Your Matches ========");
            displayAllVehicles(results);
        }

    }


    public void filterByYearRange(){
        System.out.print("What Is the Min year:");
        int userminyear = scanner.nextInt();

        System.out.print("What Is the Max year:");
        int usermaxyear = scanner.nextInt();

        ArrayList<Vehicle> results = new ArrayList<>();

        for(Vehicle vehicle : dealership.getAllVehicles()){
            if(vehicle.getYear()>= userminyear && vehicle.getYear()<=usermaxyear){
                results.add(vehicle);
            }

            if(results.isEmpty()){
                System.out.println(" NO Vehicles found in that year range");
            }else {
                displayAllVehicles(results);
            }
        }
    }


    public void filterByColor(){
        scanner.nextLine();
        System.out.print("What Is your Color: ");
        String userColor = scanner.nextLine().toLowerCase().trim();

        ArrayList<Vehicle> results = new ArrayList<>();
        for(Vehicle vehicle : dealership.getAllVehicles()){
            if(vehicle.getColor().toLowerCase().contains(userColor)){
                results.add(vehicle);
            }
        }

        if(results.isEmpty()){
            System.out.println("No Vehicles found that matches  ");
        }else {
            displayAllVehicles(results);
        }
    }

    public void  vehiclesByMileRange(){
        System.out.print("What is the Minimum Mile Range: ");
        int usermin = scanner.nextInt();

        System.out.print("What is the Maximum Mile Range: ");
        int usermax = scanner.nextInt();

        ArrayList<Vehicle> results = new ArrayList<>();

        for(Vehicle vehicle : dealership.getAllVehicles()){
            if(vehicle.getOdometer() >= usermin && vehicle.getOdometer() <= usermax){
                results.add(vehicle);
            }
        }

        if(results.isEmpty()){
            System.out.println("No Vehicles match that mile range ");
        }else {
            displayAllVehicles(results);
        }
    }

    public void  vehiclesByType() {
        System.out.println("Enter Vehicle type: ");
        System.out.println("1- SUV");
        System.out.println("2- CAR");
        System.out.println("3- Truck");
        System.out.print("Enter Your Choice: ");
        int userType = scanner.nextInt();
        scanner.nextLine();
        System.out.println();

        String type = "";

        switch (userType){
            case 1:
                type = "SUV";
                break;
            case 2:
                type = "Car";
                break;
            case 3:
                type = "Truck";
                break;
            default:
                System.out.println("Wrong Entry Please try again !!!");
                exit();
        }

        ArrayList<Vehicle> results = new ArrayList<>();

        for(Vehicle vehicle : dealership.getAllVehicles()){
            if(vehicle.getVehicleType().equalsIgnoreCase(type)){
                results.add(vehicle);
            }
        }

        if (results.isEmpty()){
            System.out.println("No Vehicles found of " + type);
        }else {
            System.out.println("Vehicles of type " + type );
            displayAllVehicles(results);
        }



    }

    public void processAddVehicleRequest(){
        System.out.print("Enter enter the Vin: ");
        int vin = scanner.nextInt();
        scanner.nextLine();


        System.out.print("Please enter the year: ");
        int year = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Please enter the odometer: ");
        int odometer = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Please enter the make: ");
        String make = scanner.nextLine();

        System.out.print("Please enter the model: ");
        String model = scanner.nextLine();

        System.out.print("Please enter the type: ");
        String vehicleType = scanner.nextLine();

        System.out.print("Please enter the color: ");
        String color = scanner.nextLine();

        System.out.print("Please enter the price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        dealership.addVehicle(new Vehicle(vin, year, odometer, make, model, vehicleType, color, price));
        DealershipFileManager.saveDealership(dealership);


    }
    public void processRemoveVehicleRequest() {
        System.out.print("Please enter the vin of the car you want to remove: ");
        int vin = scanner.nextInt();
        scanner.nextLine();

        Vehicle vehicleToRemove = null;
        for (Vehicle v : dealership.getAllVehicles()) {
            if (v.getVin() == vin) {
                vehicleToRemove = v;
                break;
            }
        }
        if (vehicleToRemove != null) {
            dealership.removeListing(vehicleToRemove);
            System.out.println(" Vehicle with VIN " + vin + " removed successfully.");

            // Save updated data
            DealershipFileManager dfm = new DealershipFileManager();
            dfm.saveDealership(dealership);
        } else {
            System.out.println(" No vehicle found with VIN " + vin + ".");
        }


    }


    private void exit(){
        System.out.println("You Have Exited the Application Good Bye");
        System.exit(0);
    }


    public void  sellOrLease(){
        System.out.print("What if the Vin Number of the Vehicle: ");
        int uservinentry = scanner.nextInt();

        Vehicle selectedVehicle = null;
        Vehicle vehicle1 = null;

        for(Vehicle vehicle : dealership.getAllVehicles()){
            if (vehicle.getVin() == uservinentry){
                selectedVehicle = vehicle;
                break;
            }

            System.out.println("Vin Matched with " + " " + vehicle1.getVin() + " " + vehicle1.getMake() + " " + vehicle1.getModel() + " " + vehicle1.getYear() );
        }


        Contract contract = null;

        if(selectedVehicle == null)
            System.out.println("No Vehicle Matches your vin entry: ");
     return;

        System.out.print("Customer Name: ");
        String customername = scanner.nextLine();

        System.out.print("Customer Email: ");
        String customeremail = scanner.nextLine();

        System.out.print("Are you leasing or Finance (L - leasing OR F - financing): ");
        String optionsfl = scanner.nextLine().toUpperCase();

        if (optionsfl.equals("L")){
            if(selectedVehicle.getYear() < 3){
                System.out.println("Can not Lease a Vehicle That's more than three years ");
                return;
            }

           contract = new LeaseContract(y, customername ,customeremail,selectedVehicle );

        }








    }

    private void displayMenu(){
        System.out.println("============= Menu ===============");
        System.out.println("1 - Listing All Vehicles\n" +
                "2 - Search By Price \n" +
                "3 - VehiclesByMakeModel\n" +
                "4 - VehiclesByYearRange\n" +
                "5 - VehiclesByColor\n" +
                "6 - VehiclesByMileageRange\n" +
                "7 - VehiclesByType\n"+
                "8 - Add Vehicles to Inventory\n" +
                "9 - Remove Vehicles from Inventory\n" +
                        "10 - Buy Lease A Vehicle \n" +
                "99 - Quit");


    }
}
