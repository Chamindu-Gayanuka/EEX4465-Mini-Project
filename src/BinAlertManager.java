import java.util.PriorityQueue;

public class BinAlertManager {
    private PriorityQueue<BinAlert> alertQueue = new PriorityQueue<>();

    // addAlert method adds a new alert to the queue
    public void addAlert(BinAlert alert) {
        alertQueue.add(alert);
    }

    // hasAlerts method checks if there are any alerts in the queue
    public boolean hasAlerts() {
        return !alertQueue.isEmpty();
    }

    // getNextAlert method retrieves and removes the next alert from the queue
    public BinAlert getNextAlert() {
        return alertQueue.poll();
    }
}
