/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package assignment;

/**
 *
 * @author User
 */
import java.io.*;
import java.util.*;

class Vehicle {
    String name;
    int capacity;
    double ratePerKm;
    double speed;
    double fuelEfficiency;

    public Vehicle(String name, int capacity, double ratePerKm, double speed, double fuelEfficiency) {
        this.name = name;
        this.capacity = capacity;
        this.ratePerKm = ratePerKm;
        this.speed = speed;
        this.fuelEfficiency = fuelEfficiency;
    }
}

class Delivery {
    int source;
    int destination;
    int weight;
    int vehicleType; // 0=Van,1=Truck,2=Lorry
    double distance;
    double deliveryCost;
    double fuelUsed;
    double fuelCost;
    double totalCost;
    double profit;
    double customerCharge;
    double time;

    public Delivery(int source, int destination, int weight, int vehicleType) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
        this.vehicleType = vehicleType;
    }
}

public class LogisticsSystem {
    static final int MAX_CITIES = 30;
    static final int MAX_DELIVERIES = 50;
    static final double FUEL_PRICE = 310;

    static String[] cities = new String[MAX_CITIES];
    static int cityCount = 0;
    static int[][] distances = new int[MAX_CITIES][MAX_CITIES];
    static Vehicle[] vehicles = {
            new Vehicle("Van", 1000, 30, 60, 12),
            new Vehicle("Truck", 5000, 40, 50, 6),
            new Vehicle("Lorry", 10000, 80, 45, 4)
    };
    static Delivery[] deliveries = new Delivery[MAX_DELIVERIES];
    static int deliveryCount = 0;

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        loadData();
        int choice;
        do {
            System.out.println("\n===== LOGISTICS MANAGEMENT SYSTEM =====");
            System.out.println("1. City Management");
            System.out.println("2. Distance Management");
            System.out.println("3. Vehicle Management");
            System.out.println("4. Delivery Requests");
            System.out.println("5. Reports");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1: cityMenu(); break;
                case 2: distanceMenu(); break;
                case 3: displayVehicles(); break;
                case 4: deliveryMenu(); break;
                case 5: generateReport(); break;
                case 6: saveData(); System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while (choice != 6);
    }

    // ===================== City Management =====================
    static void cityMenu() {
        System.out.println("\n--- City Management ---");
        System.out.println("1. Add City");
        System.out.println("2. Rename City");
        System.out.println("3. Remove City");
        System.out.println("4. Display Cities");
        System.out.print("Choice: ");
        int c = sc.nextInt(); sc.nextLine();
        switch(c) {
            case 1: addCity(); break;
            case 2: renameCity(); break;
            case 3: removeCity(); break;
            case 4: displayCities(); break;
            default: System.out.println("Invalid choice!");
        }
    }

    static void addCity() {
        if(cityCount >= MAX_CITIES) { System.out.println("City limit reached."); return; }
        System.out.print("Enter city name: ");
        String name = sc.nextLine();
        for(int i=0;i<cityCount;i++)
            if(cities[i].equalsIgnoreCase(name)) { System.out.println("City already exists."); return; }
        cities[cityCount++] = name;
        System.out.println("City added successfully.");
    }

    static void renameCity() {
        displayCities();
        System.out.print("Enter city index to rename: ");
        int idx = sc.nextInt(); sc.nextLine();
        if(idx<0 || idx>=cityCount) { System.out.println("Invalid index."); return; }
        System.out.print("Enter new name: ");
        cities[idx] = sc.nextLine();
        System.out.println("City renamed successfully.");
    }

    static void removeCity() {
        displayCities();
        System.out.print("Enter city index to remove: ");
        int idx = sc.nextInt(); sc.nextLine();
        if(idx<0 || idx>=cityCount) { System.out.println("Invalid index."); return; }
        for(int i=idx;i<cityCount-1;i++) cities[i]=cities[i+1];
        cityCount--;
        System.out.println("City removed.");
    }

    static void displayCities() {
        System.out.println("\n--- Cities ---");
        for(int i=0;i<cityCount;i++)
            System.out.println(i + ". " + cities[i]);
    }

    // ===================== Distance Management =====================
    static void distanceMenu() {
        System.out.println("\n--- Distance Management ---");
        System.out.println("1. Add/Edit Distance");
        System.out.println("2. Display Distance Table");
        System.out.print("Choice: ");
        int c = sc.nextInt(); sc.nextLine();
        switch(c) {
            case 1: addDistance(); break;
            case 2: displayDistances(); break;
            default: System.out.println("Invalid choice!");
        }
    }

    static void addDistance() {
        displayCities();
        System.out.print("Enter source city index: "); int src=sc.nextInt();
        System.out.print("Enter destination city index: "); int dest=sc.nextInt();
        if(src==dest){ System.out.println("Cannot set distance to itself."); return; }
        System.out.print("Enter distance (km): "); int d=sc.nextInt(); sc.nextLine();
        distances[src][dest]=d;
        distances[dest][src]=d;
        System.out.println("Distance set successfully.");
    }

    static void displayDistances() {
        System.out.print("\t");
        for(int i=0;i<cityCount;i++) System.out.print(cities[i]+"\t");
        System.out.println();
        for(int i=0;i<cityCount;i++){
            System.out.print(cities[i]+"\t");
            for(int j=0;j<cityCount;j++){
                System.out.print(distances[i][j]+"\t");
            }
            System.out.println();
        }
    }

    // ===================== Vehicle Management =====================
    static void displayVehicles() {
        System.out.println("\n--- Vehicles ---");
        for(int i=0;i<vehicles.length;i++) {
            Vehicle v=vehicles[i];
            System.out.printf("%d. %s | Capacity: %dkg | Rate/km: %.2f | Speed: %.2f km/h | Efficiency: %.2f km/l\n",
                    i, v.name, v.capacity, v.ratePerKm, v.speed, v.fuelEfficiency);
        }
    }

    // ===================== Delivery Requests =====================
    static void deliveryMenu() {
        System.out.println("\n--- Delivery Requests ---");
        System.out.println("1. Add Delivery");
        System.out.println("2. Display Deliveries");
        System.out.print("Choice: ");
        int c=sc.nextInt(); sc.nextLine();
        switch(c) {
            case 1: addDelivery(); break;
            case 2: displayDeliveries(); break;
            default: System.out.println("Invalid choice!");
        }
    }

    static void addDelivery() {
        if(deliveryCount>=MAX_DELIVERIES){ System.out.println("Max deliveries reached."); return; }
        displayCities();
        System.out.print("Enter source city index: "); int src=sc.nextInt();
        System.out.print("Enter destination city index: "); int dest=sc.nextInt();
        if(src==dest){ System.out.println("Source and destination cannot be same."); return; }
        System.out.print("Enter weight (kg): "); int weight=sc.nextInt();
        displayVehicles();
        System.out.print("Select vehicle (0=Van,1=Truck,2=Lorry): "); int vType=sc.nextInt();
        if(weight>vehicles[vType].capacity){ System.out.println("Weight exceeds vehicle capacity."); return; }

        Delivery d=new Delivery(src,dest,weight,vType);
        calculateDelivery(d);
        deliveries[deliveryCount++]=d;

        System.out.println("\nDelivery added successfully!");
        displayDeliverySummary(d);
    }

    static void calculateDelivery(Delivery d) {
        Vehicle v = vehicles[d.vehicleType];
        int distance = distances[d.source][d.destination];
        d.distance = distance;
        d.deliveryCost = distance * v.ratePerKm * (1 + d.weight/10000.0);
        d.fuelUsed = distance / v.fuelEfficiency;
        d.fuelCost = d.fuelUsed * FUEL_PRICE;
        d.totalCost = d.deliveryCost + d.fuelCost;
        d.profit = d.deliveryCost * 0.25;
        d.customerCharge = d.totalCost + d.profit;
        d.time = distance / v.speed;
    }

    static void displayDeliveries() {
        System.out.println("\n--- Deliveries ---");
        for(int i=0;i<deliveryCount;i++){
            displayDeliverySummary(deliveries[i]);
        }
    }

    static void displayDeliverySummary(Delivery d) {
        System.out.println("======================================================");
        System.out.println("From: " + cities[d.source]);
        System.out.println("To: " + cities[d.destination]);
        System.out.println("Distance: " + d.distance + " km");
        System.out.println("Vehicle: " + vehicles[d.vehicleType].name);
        System.out.println("Weight: " + d.weight + " kg");
        System.out.printf("Base Cost: %.2f LKR\n", d.deliveryCost);
        System.out.printf("Fuel Used: %.2f L\n", d.fuelUsed);
        System.out.printf("Fuel Cost: %.2f LKR\n", d.fuelCost);
        System.out.printf("Operational Cost: %.2f LKR\n", d.totalCost);
        System.out.printf("Profit: %.2f LKR\n", d.profit);
        System.out.printf("Customer Charge: %.2f LKR\n", d.customerCharge);
        System.out.printf("Estimated Time: %.2f hours\n", d.time);
        System.out.println("======================================================");
    }

    // ===================== Reports =====================
    static void generateReport() {
        System.out.println("\n--- Performance Report ---");
        double totalDistance=0,totalTime=0,totalRevenue=0,totalProfit=0;
        int maxDist=Integer.MIN_VALUE,minDist=Integer.MAX_VALUE;
        for(int i=0;i<deliveryCount;i++){
            Delivery d=deliveries[i];
            totalDistance+=d.distance;
            totalTime+=d.time;
            totalRevenue+=d.customerCharge;
            totalProfit+=d.profit;
            if(d.distance>maxDist) maxDist=(int)d.distance;
            if(d.distance<minDist) minDist=(int)d.distance;
        }
        System.out.println("Total Deliveries Completed: "+deliveryCount);
        System.out.println("Total Distance Covered: "+totalDistance+" km");
        System.out.println("Average Delivery Time: "+(deliveryCount>0 ? totalTime/deliveryCount : 0)+" hours");
        System.out.println("Total Revenue: "+totalRevenue+" LKR");
        System.out.println("Total Profit: "+totalProfit+" LKR");
        System.out.println("Longest Route: "+(deliveryCount>0 ? maxDist : 0)+" km");
        System.out.println("Shortest Route: "+(deliveryCount>0 ? minDist : 0)+" km");
    }

    // ===================== File Handling =====================
    static void saveData() {
        try {
            PrintWriter pw = new PrintWriter("routes.txt");
            pw.println(cityCount);
            for(int i=0;i<cityCount;i++) pw.println(cities[i]);
            for(int i=0;i<cityCount;i++){
                for(int j=0;j<cityCount;j++) pw.print(distances[i][j]+" ");
                pw.println();
            }
            pw.close();

            pw = new PrintWriter("deliveries.txt");
            pw.println(deliveryCount);
            for(int i=0;i<deliveryCount;i++){
                Delivery d=deliveries[i];
                pw.println(d.source+" "+d.destination+" "+d.weight+" "+d.vehicleType);
            }
            pw.close();
            System.out.println("Data saved successfully.");
        } catch(Exception e){ System.out.println("Error saving data: "+e.getMessage()); }
    }

    static void loadData() {
        try {
            File f = new File("routes.txt");
            if(f.exists()){
                Scanner s = new Scanner(f);
                cityCount = s.nextInt(); s.nextLine();
                for(int i=0;i<cityCount;i++) cities[i]=s.nextLine();
                for(int i=0;i<cityCount;i++){
                    for(int j=0;j<cityCount;j++) distances[i][j]=s.nextInt();
                    if(s.hasNextLine()) s.nextLine();
                }
                s.close();
            }

            f = new File("deliveries.txt");
            if(f.exists()){
                Scanner s = new Scanner(f);
                deliveryCount = s.nextInt(); s.nextLine();
                for(int i=0;i<deliveryCount;i++){
                    int src=s.nextInt(),dest=s.nextInt(),w=s.nextInt(),v=s.nextInt();
                    deliveries[i] = new Delivery(src,dest,w,v);
                    calculateDelivery(deliveries[i]);
                }
                s.close();
            }

        } catch(Exception e){ System.out.println("Error loading data: "+e.getMessage()); }
    }
}



