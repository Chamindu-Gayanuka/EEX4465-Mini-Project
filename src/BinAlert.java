public class BinAlert implements Comparable<BinAlert>{
    public String id, type, location;
    public int fillLevel;
    public String time;

    public BinAlert(String id, String type, String location, int fillLevel, String time) {
        this.id = id;
        this.type = type;
        this.location = location;
        this.fillLevel = fillLevel;
        this.time = time;
    }

    // Compare by fill level (higher first), then by time (earlier first)
    @Override
    public int compareTo(BinAlert other) {
        if (this.fillLevel != other.fillLevel)
            return other.fillLevel - this.fillLevel; // higher first
        return this.time.compareTo(other.time); // earlier first
    }

    @Override
    public String toString() {
        return id + " (" + type + ", " + fillLevel + "%, " + location + ")";
    }
}
