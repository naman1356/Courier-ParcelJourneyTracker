package EVALUATION_1;
import java.util.*;
import java.util.stream.*;

public class CourierService {
	
	HashMap<String, Parcel> parcels = new HashMap<>();
    ArrayList<DeliveryStaff> staffList = new ArrayList<>();

        // Register parcel
    void registerParcel(String id, String sender, String recipient, String dest, int expectedDays, int day) {
        if (parcels.containsKey(id)) {
            System.out.println("Error: Parcel " + id + " already exists.");
            return;
        }
        parcels.put(id, new Parcel(id, sender, recipient, dest, expectedDays, day));
        System.out.println("Registered " + id + " | Sender: " + sender
                + " | Recipient: " + recipient + " | Destination: " + dest);
    }

    // Assigning parcel to staff 
    void assignStaff(String id, int day) {
        Parcel p = parcels.get(id);
        if (p == null) {
            System.out.println("Error: Parcel " + id + " not found.");
            return;
        }
        for (DeliveryStaff s : staffList) {
            if (s.supports(p.destination)) {
                p.staff = s;
                s.parcelCount++;
                p.history.add("Day " + day + ": Assigned to " + s.name);
                System.out.println(id + " assigned to " + s.name);
                return;
            }
        }
        System.out.println("Error: No staff supports " + p.destination);
    }

    void updateStage(String id, int day) {
        Parcel p = parcels.get(id);
        if (p == null) {
            System.out.println("Error: Parcel " + id + " not found.");
        } else if (p.isClosed()) {
            System.out.println("Error: " + id + " is already closed.");
        } else if (p.stage == 3) {
            System.out.println("Error: " + id + " is Out for Delivery. Record an attempt instead.");
        } else if (p.stage == 2 && p.staff == null) {
            System.out.println("Error: Assign staff to " + id + " before Out for Delivery.");
        } else {
            p.stage++;
            p.history.add("Day " + day + ": " + Parcel.STAGES[p.stage]);
            System.out.println(id + " -> " + Parcel.STAGES[p.stage]);
        }
    }

    // Recording delivery attempt 
    void recordAttempt(String id, boolean success, String reason, int day) {
        Parcel p = parcels.get(id);
        if (p == null || p.stage != 3 || p.isClosed()) {
            System.out.println("Error: " + id + " is not Out for Delivery.");
            return;
        }
        if (success) {
            p.delivered = true;
            p.endDay = day;
            p.history.add("Day " + day + ": Delivered to " + p.recipient);
            System.out.println(id + " DELIVERED");
        } else {
            p.failedAttempts++;
            p.history.add("Day " + day + ": Attempt " + p.failedAttempts + " failed (" + reason + ")");
            System.out.println(id + " attempt failed: " + reason);
            if (p.failedAttempts == 3) {
                p.returned = true;
                p.endDay = day;
                p.history.add("Day " + day + ": Returned to sender");
                System.out.println(id + " returned to sender");
            }
        }
    }

    // Track a parcel's full journey
    void track(String id) {
        Parcel p = parcels.get(id);
        System.out.println("\n--- Tracking " + id + " ---");
        if (p == null) {
            System.out.println("Parcel not found.");
            return;
        }
        System.out.println("Sender: " + p.sender + " | Recipient: " + p.recipient);
        System.out.println("Destination: " + p.destination + " | Status: " + p.getStatus());
        for (String h : p.history) {
            System.out.println("  " + h);
        }
    }

    // Destination-wise delivery count
    void destinationReport() {
        HashMap<String, Integer> counts = new HashMap<>();
        for (Parcel p : parcels.values()) {
            counts.put(p.destination, counts.getOrDefault(p.destination, 0) + 1);
        }
        System.out.println("\n=== Destination-wise Count ===");
        for (String d : new TreeMap<>(counts).keySet()) {
            System.out.println(d + " : " + counts.get(d));
        }
    }

    // Delayed parcels
    void delayedReport(int currentDay) {
        System.out.println("\n=== Delayed Parcels ===");
        for (Parcel p : parcels.values()) {
            if (p.isDelayed(currentDay)) {
                System.out.println(p.id + " | " + p.destination + " | Expected " + p.expectedDays
                        + " days | Status: " + p.getStatus());
            }
        }
    }

    // Successful deliveries (sorted by delivery day, using Stream + Comparator)
    void successfulReport() {
        System.out.println("\n=== Successful Deliveries ===");
        List<Parcel> list = parcels.values().stream()
                .filter(p -> p.delivered)
                .sorted(Comparator.comparingInt(p -> p.endDay))
                .collect(Collectors.toList());
        for (Parcel p : list) {
            System.out.println(p.id + " | " + p.recipient + " | Delivered on Day " + p.endDay);
        }
        System.out.println("Total: " + list.size());
    }

    // Unsuccessful (returned) parcels
    void returnedReport() {
        System.out.println("\n=== Unsuccessful (Returned) Parcels ===");
        for (Parcel p : parcels.values()) {
            if (p.returned) {
                System.out.println(p.id + " | " + p.destination + " | Failed attempts: " + p.failedAttempts);
            }
        }
    }

}
