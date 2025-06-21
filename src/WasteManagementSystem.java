import java.util.*;

public class WasteManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Graph cityGraph = new Graph();
        TruckManager truckManager = new TruckManager();
        BinAlertManager alertManager = new BinAlertManager();

        System.out.println("\n____Welcome to the Waste Management System!____\n");

        System.out.println("Enter number of zones: ");
        int zones = sc.nextInt();

        System.out.println("Enter number of roads: ");
        int roads = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter road data (From To Distance):");
        for (int i = 0; i < roads; i++) {
            String[] parts = sc.nextLine().split(" ");
            cityGraph.addEdge(parts[0], parts[1], Integer.parseInt(parts[2]));
        }

        System.out.println("Enter number of trucks: ");
        int truckCount = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter truck data (TruckID Type Location):");
        for (int i = 0; i < truckCount; i++) {
            String[] parts = sc.nextLine().split(" ");
            truckManager.addTruck(new Truck(parts[0], parts[1], parts[2]));
        }

        System.out.println("Enter number of bin alerts: ");
        int alertCount = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter bin alert data (BinID Type Location FillLevel Time)");
        for (int i = 0; i < alertCount; i++){
            String[] parts = sc.nextLine().split(" ");
            alertManager.addAlert(new BinAlert(parts[0], parts[1], parts[2], Integer.parseInt(parts[3]), parts[4]));
        }

        System.out.println("\nProcessing Bin Alerts by Priority...\n");

        int countNumber = 1;
        while (alertManager.hasAlerts()){
            BinAlert alert = alertManager.getNextAlert();
            Truck truck = truckManager.findNearestTruck(alert.type, alert.location, cityGraph);

            System.out.println("[" + countNumber +"]" + alert);
            countNumber++;
            if (truck != null){
                int distance = cityGraph.getShortestDistance(truck.location, alert.location);
                truckManager.markTruckBusy(truck);
                System.out.println(" \uD83D\uDE9A Assigned Truck: " + truck.id);         // 🚚
                System.out.println(" \uD83D\uDCCD From: " + truck.location);             // 📍
                System.out.println(" \uD83D\uDCCF Distance: " + distance + " meters\n"); // 📏
            }
            else {
                System.out.println(" └─ No available truck found for this alert.\n");
            }
        }
        sc.close();
    }
}
