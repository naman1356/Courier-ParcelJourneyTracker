Courier Parcel Journey Tracker

A console-based Java application that tracks courier parcels from registration to final delivery (or return to sender). It records every status update, assigns parcels to delivery staff by area, handles failed delivery attempts, and generates summary reports.

Built as a Java Object Oriented Programming course project (Chitkara University).

Table of Contents
Features
Tech Stack and Concepts
Project Design
Shipment Lifecycle
Getting Started
Sample Output
Demo Scenario
Scope and Future Work
Author
Features
Parcel registration: register parcels with a unique tracking ID, sender and recipient details, and destination. Duplicate IDs are rejected.
Shipment stages and history: predefined stages (Registered, Picked Up, In Transit, Out for Delivery) with a chronological, day-wise status history for each parcel.
Staff assignment: parcels are assigned to delivery staff who support the destination area.
Delivery attempts: record successful and unsuccessful delivery attempts with reasons. After 3 failed attempts a parcel is automatically returned to the sender.
Reports:
Destination-wise shipment counts
Delayed parcels
Successful deliveries (sorted by delivery day)
Unsuccessful (returned) parcels
Parcel tracking: view a parcel's full journey, current status and details by ID.
Input validation: clear error messages for duplicate IDs, unknown parcels, unassigned staff and out-of-order stage updates.
Tech Stack and Concepts
Language: Java (JDK 8 or later)
IDE used: Eclipse
Concepts demonstrated:
Object Oriented Programming (classes, objects, constructors, encapsulation of data and behaviour)
ArrayList for parcel history and staff lists
HashMap for parcel lookup by ID and destination counting
TreeMap for sorted report output
Comparator for sorting
Stream API (filter, sorted, collect) for the successful deliveries report
Project Design

The application is made up of four classes:

Class	Responsibility
Parcel	Stores parcel details, current stage, failed attempts, outcome flags and the status history. Provides isClosed(), isDelayed() and getStatus().
DeliveryStaff	Stores the staff member's name, supported delivery areas and number of assigned parcels. Provides supports(destination).
CourierService	Holds all business logic: registerParcel, assignStaff, updateStage, recordAttempt, track and the report methods.
Main	Entry point. Sets up staff and runs a demo scenario.

Data structures

Structure	Used for
HashMap<String, Parcel>	Storing parcels by unique ID (fast lookup, duplicate detection)
ArrayList<String>	Chronological status history of each parcel
ArrayList<DeliveryStaff>	List of delivery staff
TreeMap	Alphabetically sorted destination report
Shipment Lifecycle
Registered -> Picked Up -> In Transit -> Out for Delivery -> Delivered
                                               |
                                               +-- failed attempt (x3) --> Returned to Sender

Rules enforced by the system:

A parcel cannot move past a stage out of order.
A parcel must have delivery staff assigned before it goes Out for Delivery.
Delivery attempts can only be recorded when a parcel is Out for Delivery.
A closed parcel (delivered or returned) cannot be updated further.
A parcel is delayed if the days taken (or elapsed so far) exceed its expected delivery days.
Getting Started
Prerequisites
JDK 8 or later installed
Any Java IDE (Eclipse, IntelliJ IDEA, VS Code) or the command line
Run from the command line
bash
# Clone the repository
git clone https://github.com/<your-username>/<your-repo-name>.git
cd <your-repo-name>

# Compile
javac Main.java

# Run
java Main
Run in Eclipse
Create a new Java project and add Main.java to the src folder.
Right-click Main.java and choose Run As > Java Application.
View the output in the Console tab.

The program needs no user input. It runs a built-in demo and prints the results.

Sample Output
=== Register (Day 1) ===
Registered P001 | Sender: Aman | Recipient: Neha | Destination: Delhi
Registered P002 | Sender: Bhavna | Recipient: Rohit | Destination: Mumbai
Registered P003 | Sender: Chirag | Recipient: Kiran | Destination: Delhi
Registered P004 | Sender: Divya | Recipient: Manav | Destination: Ludhiana
Registered P005 | Sender: Esha | Recipient: Tarun | Destination: Chandigarh
Error: Parcel P001 already exists.

=== Assign Staff ===
P001 assigned to Ravi
P002 assigned to Simran
P003 assigned to Ravi
P004 assigned to Amit
P005 assigned to Ravi

Tracking a parcel that was returned after three failed attempts:

--- Tracking P004 ---
Sender: Divya | Recipient: Manav
Destination: Ludhiana | Status: Returned to Sender
  Day 1: Registered
  Day 1: Assigned to Amit
  Day 2: Picked Up
  Day 3: In Transit
  Day 4: Out for Delivery
  Day 4: Attempt 1 failed (Wrong address)
  Day 5: Attempt 2 failed (Phone off)
  Day 6: Attempt 3 failed (Refused)
  Day 6: Returned to sender

Reports:

=== Destination-wise Count ===
Chandigarh : 1
Delhi : 2
Ludhiana : 1
Mumbai : 1

=== Delayed Parcels ===
P005 | Chandigarh | Expected 2 days | Status: In Transit
P001 | Delhi | Expected 3 days | Status: Delivered

=== Successful Deliveries ===
P002 | Rohit | Delivered on Day 4
P001 | Neha | Delivered on Day 5
P003 | Kiran | Delivered on Day 6
Total: 3

=== Unsuccessful (Returned) Parcels ===
P004 | Ludhiana | Failed attempts: 3
Demo Scenario
Parcel	What happens	Outcome
P001	Delivered on Day 5, expected in 3 days	Delivered, delayed
P002	Delivered on Day 4, expected in 4 days	Delivered on time
P003	Two failed attempts, then delivered on Day 6	Delivered
P004	Three failed attempts	Returned to sender
P005	Stops at In Transit, expected in 2 days	Still delayed
P001 (duplicate)	Registered a second time	Rejected with an error
Scope and Future Work

In scope: parcel registration, stage tracking with history, staff assignment by area, delivery attempt handling, and reporting.

Possible improvements:

Persistent storage using a database with JDBC
Interactive menu so users can enter parcels themselves
Real dates and times instead of day numbers
Graphical user interface
Customer notifications on status changes
Author

Naman Khurana Roll No: 2510993031 B.E. Computer Science and Engineering (AI and ML), Chitkara University
