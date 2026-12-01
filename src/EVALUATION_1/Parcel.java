package EVALUATION_1;
import java.util.*;
import java.util.stream.*;
public class Parcel {
	
	static final String[] STAGES = {"Registered", "Picked Up", "In Transit", "Out for Delivery"};

    String id, sender, recipient, destination;
    int registeredDay, expectedDays;
    int stage = 0;
    int failedAttempts = 0;
    int endDay = -1;                 
    boolean delivered = false;
    boolean returned = false;
    DeliveryStaff staff = null;
    ArrayList<String> history = new ArrayList<>();

    Parcel(String id, String sender, String recipient, String destination, int expectedDays, int day) {
        this.id = id;
        this.sender = sender;
        this.recipient = recipient;
        this.destination = destination;
        this.expectedDays = expectedDays;
        this.registeredDay = day;
        history.add("Day " + day + ": " + STAGES[0]);
    }

    boolean isClosed() {
        return delivered || returned;
    }

    boolean isDelayed(int currentDay) {
        int last = isClosed() ? endDay : currentDay;
        return !returned && (last - registeredDay) > expectedDays;
    }

    String getStatus() {
        if (delivered) return "Delivered";
        if (returned) return "Returned to Sender";
        return STAGES[stage];
    }

}
