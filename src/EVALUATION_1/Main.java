package EVALUATION_1;

import java.util.*;
import java.util.stream.*;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CourierService service = new CourierService();

        service.staffList.add(new DeliveryStaff("Ravi", "Delhi", "Chandigarh"));
        
        service.staffList.add(new DeliveryStaff("Simran", "Mumbai"));
        
        service.staffList.add(new DeliveryStaff("Amit", "Ludhiana"));
        

        System.out.println("=== Register (Day 1) ===");
        
        service.registerParcel("P001", "Aman", "Neha", "Delhi", 3, 1);
        service.registerParcel("P002", "Bhavna", "Rohit", "Mumbai", 4, 1);
        service.registerParcel("P003", "Chirag", "Kiran", "Delhi", 5, 1);
        
        service.registerParcel("P004", "Divya", "Manav", "Ludhiana", 5, 1);
        service.registerParcel("P005", "Esha", "Tarun", "Chandigarh", 2, 1);
        service.registerParcel("P001", "Zed", "Zoe", "Pune", 2, 1);   // duplicate ID

        System.out.println("\n=== Assign Staff ===");
        service.assignStaff("P001", 1);
        
        
        service.assignStaff("P002", 1);
        service.assignStaff("P003", 1);
        service.assignStaff("P004", 1);
        service.assignStaff("P005", 1);
        

        System.out.println("\n=== Shipment Updates ===");
        
      
        service.updateStage("P001", 2);
        
        service.updateStage("P001", 3);
        service.updateStage("P001", 4);
        service.recordAttempt("P001", true, "", 5);

        
        service.updateStage("P002", 2);
        service.updateStage("P002", 3);
        service.updateStage("P002", 3);
        service.recordAttempt("P002", true, "", 4);

     
        service.updateStage("P003", 2);
        service.updateStage("P003", 3);
        service.updateStage("P003", 4);
        service.recordAttempt("P003", false, "Recipient not home", 4);
        service.recordAttempt("P003", false, "Address locked", 5);
        
        service.recordAttempt("P003", true, "", 6);

     
        
        
        service.updateStage("P004", 2);
        service.updateStage("P004", 3);
        
        service.updateStage("P004", 4);
        service.recordAttempt("P004", false, "Wrong address", 4);
        service.recordAttempt("P004", false, "Phone off", 5);
        service.recordAttempt("P004", false, "Refused", 6);

     
        service.updateStage("P005", 2);
        service.updateStage("P005", 3);
        service.recordAttempt("P005", true, "", 7);   

        service.track("P003");
        service.track("P004");
        service.track("P999");

        service.destinationReport();
        service.delayedReport(8);
        service.successfulReport();
        service.returnedReport();

	}

}
