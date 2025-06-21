import java.util.*;

public class TruckManager {
    private List<Truck> trucks = new ArrayList<>();

    // Adds a new truck
    public void addTruck(Truck truck) {
        trucks.add(truck);
    }

    // Finds the nearest truck that is available and matches the waste type
    public Truck findNearestTruck(String wasteType, String binLocation, Graph cityGraph){
        Truck closestTruck = null;
        int minDistance = Integer.MAX_VALUE;

        // Find through all trucks, the closest one that is available and matches the waste type
        for (Truck truck : trucks) {
            if (truck.isAvailable && truck.type.equalsIgnoreCase(wasteType)){
                int distance = cityGraph.getShortestDistance(truck.location, binLocation);
                if (distance > 0 && distance < minDistance) {
                    minDistance = distance;
                    closestTruck = truck;
                }
            }
        }
        return closestTruck;
    }

    // Marks a truck as busy
    public void markTruckBusy(Truck truck) {
        truck.isAvailable = false;
    }
}
