public class Truck {
    public String id, type, location;
    public boolean isAvailable;

    public Truck(String id, String type, String location) {
        this.id = id;
        this.type = type;
        this.location = location;
        this.isAvailable = true;
    }
}
