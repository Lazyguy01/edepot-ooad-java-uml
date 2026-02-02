# Object Oriented Analysis & Design — eDepot System
## OOAD Coursework Report

---

## 1. UML Use Case Diagram

The use case diagram below models the primary functionality of the eDepot system from the perspective of its three actors. The system boundary is labelled "eDepot System" to clearly define the scope of the application.

I identified three actors based on the requirements:
- **User** — the base actor; can authenticate to the system.
- **Driver** — inherits from User; can additionally view their own work schedule.
- **Depot Manager** — inherits from Driver (since depot managers are also drivers themselves, as stated in the requirements). The Depot Manager can create work schedules, reassign vehicles between depots, and archive completed schedules.

The <<uses>> relationship is used throughout to denote shared functionality. For example, "Create Work Schedule" <<uses>> "Authenticate User" because a manager must be logged in before they can create a schedule. Similarly, "Create Work Schedule" <<uses>> "Assign Drivers", "Assign Vehicles", and "Notify Drivers" because these are reusable sub-functions that are always invoked when creating a schedule.

I chose to add "Check Vehicle Availability" as a separate use case used by "Reassign Vehicle", because the requirements explicitly state that reassignment can only occur if the vehicle has no active or pending work schedule — this check is a distinct piece of functionality.

**Assumption:** I have assumed that archiving a work schedule is a manual action performed by the Depot Manager, though in practice it could also be triggered automatically by the system when the end date passes.

*[Insert usecase_diagram_corrected.png here]*

---

## 2. List of Nouns from the Requirements Document

The following nouns were extracted directly from the requirements document. They represent potential objects, attributes, or concepts within the eDepot system:

| # | Noun | Source in Requirements |
|---|------|----------------------|
| 1 | eDepot system | "The eDepot system is designed to manage..." |
| 2 | HGV (Heavy Goods Vehicle) | "...a collection of HGV depots..." |
| 3 | Depot | "...depots for a haulage company" |
| 4 | Haulage company | "...for a haulage company" |
| 5 | Vehicle | "...a collection of vehicles, drivers..." |
| 6 | Driver | "...vehicles, drivers and a depot manager..." |
| 7 | Depot Manager | "...a depot manager who is responsible..." |
| 8 | Work Schedule | "...organising a work schedule between them" |
| 9 | Truck | "There are two types of vehicles, trucks and tankers..." |
| 10 | Tanker | "...trucks and tankers..." |
| 11 | Make | "...vehicle make, model, weight & reg no" |
| 12 | Model | "...vehicle make, model, weight & reg no" |
| 13 | Weight | "...vehicle make, model, weight & reg no" |
| 14 | Registration Number | "...weight & reg no" |
| 15 | Max Cargo Capacity | "...trucks having a max cargo capacity..." |
| 16 | Max Liquid Capacity | "...tankers having a max liquid capacity..." |
| 17 | Type (liquid type) | "...and type (i.e. chemicals, oils etc.)" |
| 18 | Username | "...have a username and password..." |
| 19 | Password | "...username and password..." |
| 20 | User | "All users of the system..." |
| 21 | Client | "...the client's name..." |
| 22 | Client's Name | "...along with the client's name..." |
| 23 | Job Start Date/Time | "...the job start and end date and time" |
| 24 | Job End Date/Time | "...start and end date and time" |
| 25 | Notification | "...drivers are also informed that an update..." |
| 26 | State (schedule state) | "...initially exists in a pending state..." |
| 27 | Duration | "...a maximum duration of 72 hours" |

---

## 3. Revised List of Nouns — Candidate Classes

After reviewing the nouns identified in Section 2, I filtered out those that should not become classes and identified which are better suited as attributes. The justification for each decision is provided below.

### Candidate Classes (Accepted)

| Noun | Decision | Justification |
|------|----------|---------------|
| Depot | **Class** | A core entity — each depot manages vehicles, drivers, and has a manager. It has its own identity and behaviour. |
| Vehicle | **Abstract Class** | A generalisation of Truck and Tanker. Shares common attributes (make, model, weight, regNo) while allowing subclasses to add their own. |
| Truck | **Class** | A specific type of Vehicle with its own unique attribute (maxCargoCapacity). Inherits from Vehicle. |
| Tanker | **Class** | A specific type of Vehicle with unique attributes (maxLiquidCapacity, liquidType). Inherits from Vehicle. |
| Driver | **Class** | A system user who can view their work schedule and receive notifications. Inherits from User. |
| Depot Manager | **Class** | A specialised Driver who can create work schedules, assign resources, and reassign vehicles. Inherits from Driver. |
| User | **Abstract Class** | A generalisation for all system users (Drivers and Depot Managers). Holds shared authentication credentials. |
| Work Schedule | **Class** | A key domain entity that records the assignment of vehicles and drivers to a job, including dates and state. |
| Client | **Class** | Represents the customer who requests the haulage job. Has its own identity (clientName). |
| Notification | **Class** | Represents a message sent to drivers when their work schedule is updated. Has its own attributes and behaviour (send). |

### Nouns Excluded from Classes

| Noun | Decision | Justification | Likely Owner |
|------|----------|---------------|-------------|
| eDepot system | Excluded | This is the system itself, not an object within it. It acts as the system boundary in the use case diagram. | N/A |
| HGV | Excluded | This is a category description, not a distinct object. Trucks and Tankers already capture this concept. | N/A |
| Haulage company | Excluded | Out of scope — the system manages depots for one company. Not modelled as a separate entity. | N/A |
| Make | **Attribute** | A simple property of a vehicle (e.g. "Volvo"), not complex enough to be its own class. | Vehicle |
| Model | **Attribute** | A simple property of a vehicle (e.g. "FH16"), similar to Make. | Vehicle |
| Weight | **Attribute** | A numeric value (double) describing the vehicle's weight. | Vehicle |
| Registration Number | **Attribute** | A unique identifier for each vehicle. Stored as a string. | Vehicle |
| Max Cargo Capacity | **Attribute** | Specific to Truck. A numeric value representing maximum cargo load. | Truck |
| Max Liquid Capacity | **Attribute** | Specific to Tanker. A numeric value representing maximum liquid volume. | Tanker |
| Type (liquid type) | **Attribute** | Describes the kind of liquid a tanker carries (e.g. chemicals, oils). Stored as a string. | Tanker |
| Username | **Attribute** | A login credential. Simple string value, not complex enough for its own class. | User |
| Password | **Attribute** | A login credential. Simple string value. | User |
| Client's Name | **Attribute** | A property of the Client class, not a class in itself. | Client |
| Job Start Date/Time | **Attribute** | A temporal value (DateTime) for when the work begins. | WorkSchedule |
| Job End Date/Time | **Attribute** | A temporal value (DateTime) for when the work ends. | WorkSchedule |
| State | **Enumeration** | The schedule's lifecycle state (Pending, Active, Archived). Modelled as a ScheduleState enum. | WorkSchedule |
| Duration | Excluded | Not stored as a separate field — it can be derived from the difference between startDateTime and endDateTime. The 72-hour constraint is a validation rule, not a stored attribute. | N/A |

---

## 4. UML Class Diagram

The class diagram below represents the structural model of the eDepot system. I have used inheritance (generalisation), associations, aggregation, and composition to capture the relationships between classes.

Key design decisions:
- **User** is abstract because no plain "User" objects exist — every user is either a Driver or a Depot Manager.
- **Vehicle** is abstract because every vehicle is either a Truck or a Tanker.
- **Depot → Vehicle** uses aggregation (◇) because vehicles can be reassigned to a different depot. If a depot closes, the vehicles are not destroyed — they can be moved elsewhere.
- **Depot → DepotManager** uses composition (◆) because each depot must have exactly one manager, and the manager's role is tied to the depot.
- **DepotManager → WorkSchedule** has a "creates" association because the depot manager is responsible for organising schedules.
- **Inheritance** arrows always point from the subclass to the superclass (e.g. Truck → Vehicle, not the other way around).
- I used **protected (#)** visibility for attributes in superclasses (User and Vehicle) so that subclasses can access them directly, as recommended in the lecturer's best practice guide.

**Assumption:** I have modelled ScheduleState as an enumeration (Pending, Active, Archived) rather than using simple strings, as this provides type safety and makes the state transitions explicit.

*[Insert class_diagram_corrected.png here]*

---

## 5. Class Attributes

All class attributes are listed below with their data types and visibility.

### User (abstract)
| Visibility | Attribute | Data Type |
|-----------|-----------|-----------|
| # (protected) | username | String |
| # (protected) | password | String |

### Driver
| Visibility | Attribute | Data Type |
|-----------|-----------|-----------|
| - (private) | driverId | String |

### DepotManager
*No additional attributes — inherits username and password from User via Driver.*

### Vehicle (abstract)
| Visibility | Attribute | Data Type |
|-----------|-----------|-----------|
| # (protected) | regNo | String |
| # (protected) | make | String |
| # (protected) | model | String |
| # (protected) | weight | double |

### Truck
| Visibility | Attribute | Data Type |
|-----------|-----------|-----------|
| - (private) | maxCargoCapacity | double |

### Tanker
| Visibility | Attribute | Data Type |
|-----------|-----------|-----------|
| - (private) | maxLiquidCapacity | double |
| - (private) | liquidType | String |

### Depot
| Visibility | Attribute | Data Type |
|-----------|-----------|-----------|
| - (private) | depotId | String |
| - (private) | name | String |

### WorkSchedule
| Visibility | Attribute | Data Type |
|-----------|-----------|-----------|
| - (private) | scheduleId | String |
| - (private) | startDateTime | DateTime |
| - (private) | endDateTime | DateTime |
| - (private) | state | ScheduleState |

### Client
| Visibility | Attribute | Data Type |
|-----------|-----------|-----------|
| - (private) | clientName | String |

### Notification
| Visibility | Attribute | Data Type |
|-----------|-----------|-----------|
| - (private) | message | String |
| - (private) | dateTime | DateTime |

### ScheduleState (enumeration)
| Value |
|-------|
| PENDING |
| ACTIVE |
| ARCHIVED |

---

## 6. UML State Diagram

This state diagram models the high-level lifecycle of a **WorkSchedule** object, as required by the brief.

A work schedule begins in the **Pending** state when it is first created. According to the requirements, the start date must be at least 48 hours in the future and the total duration cannot exceed 72 hours — these constraints are captured as guard conditions on the creation transition.

Once the job's start date arrives, the schedule transitions to **Active**, meaning the haulage job is currently in progress. When the end date passes, it moves to **Archived**, indicating the job has been completed and the record is kept for reference.

I have also included a **Cancelled** state, which represents the scenario where a pending schedule is cancelled before its start date. The requirements document does not explicitly mention cancellation, but common sense suggests that a Depot Manager should be able to cancel a job that has not yet started. This is justified by the brief's instruction to "use common sense / assumptions to define parts of the system that are poorly described."

*[Insert state_diagram_corrected.png here]*

---

## 7. UML Activity Diagram

This activity diagram models the process of **re-assigning a vehicle to another depot at a specific date and time**, including checks for currently active or pending work schedules. This is the specific use case requested in the brief.

I have used **swimlanes** to separate the Depot Manager's actions from the eDepot System's internal processing. The flow is as follows:

1. The Depot Manager selects the vehicle they want to reassign and inputs the target depot along with the desired date and time.
2. The system retrieves the vehicle's details and checks whether there is an **active** work schedule at the specified date/time. If one exists, an error message is displayed and the process ends.
3. If no active schedule exists, the system then checks for a **pending** work schedule. If one is found, a separate error message is displayed and the process ends.
4. If neither an active nor a pending schedule exists, the system updates the vehicle's depot assignment, removes the vehicle from the current depot, and adds it to the target depot.
5. Affected drivers at both depots are notified, and a confirmation message is displayed to the Depot Manager.

I deliberately separated the active and pending checks into two distinct decision points rather than combining them, because this more accurately reflects the different states described in the requirements and provides clearer error messaging to the user.

**Assumption:** Drivers at both the source and target depots are notified of the reassignment, since it may affect their future work schedules.

*[Insert activity_diagram_corrected.png here]*

---

## 8. Class Operations

All class operations are listed below with their parameters, return types, and visibility.

### User
| Visibility | Operation | Parameters | Return Type |
|-----------|-----------|------------|-------------|
| + (public) | authenticate() | — | boolean |

### Driver
| Visibility | Operation | Parameters | Return Type |
|-----------|-----------|------------|-------------|
| + (public) | viewSchedule() | — | void |
| + (public) | receiveNotification() | n: Notification | void |

### DepotManager
| Visibility | Operation | Parameters | Return Type |
|-----------|-----------|------------|-------------|
| + (public) | createWorkSchedule() | client: Client, startDateTime: DateTime, endDateTime: DateTime | WorkSchedule |
| + (public) | assignDriver() | driver: Driver, ws: WorkSchedule | void |
| + (public) | assignVehicle() | vehicle: Vehicle, ws: WorkSchedule | void |
| + (public) | reassignVehicle() | vehicle: Vehicle, newDepot: Depot | void |
| + (public) | archiveWorkSchedule() | ws: WorkSchedule | void |

### Vehicle
| Visibility | Operation | Parameters | Return Type |
|-----------|-----------|------------|-------------|
| + (public) | isAvailable() | start: DateTime, end: DateTime | boolean |

### Depot
| Visibility | Operation | Parameters | Return Type |
|-----------|-----------|------------|-------------|
| + (public) | addVehicle() | v: Vehicle | void |
| + (public) | removeVehicle() | v: Vehicle | void |

### WorkSchedule
| Visibility | Operation | Parameters | Return Type |
|-----------|-----------|------------|-------------|
| + (public) | validateDates() | — | boolean |
| + (public) | activate() | — | void |
| + (public) | archive() | — | void |

### Notification
| Visibility | Operation | Parameters | Return Type |
|-----------|-----------|------------|-------------|
| + (public) | send() | — | void |

---

## 9. UML Communication Diagram

This communication diagram models the **Create Work Schedule** use case as a success scenario. It shows how objects collaborate to fulfil the use case by exchanging numbered messages.

The diagram includes five objects, each corresponding to a class defined in the class diagram:
- **:DepotManager** — the controller that orchestrates the entire process.
- **:WorkSchedule** — the newly created schedule object.
- **:Vehicle** — checked for availability before being assigned.
- **:Notification** — created to inform drivers about the new schedule.
- **:Driver** — receives the notification about their updated work schedule.

The message sequence is:
1. The DepotManager creates a new WorkSchedule with the client, start date, and end date.
2. The WorkSchedule validates its dates (ensuring the 48-hour advance and 72-hour max duration rules).
3. The DepotManager checks if the Vehicle is available for the specified dates.
4. The DepotManager assigns a Driver to the schedule (self-call — the manager performs this action internally).
5. The DepotManager assigns a Vehicle to the schedule (self-call).
6. The DepotManager triggers the Notification to be sent.
7. The Notification is delivered to the Driver, informing them of the schedule update.

**Assumption:** This diagram models the success scenario only. In a failure scenario (e.g. invalid dates or unavailable vehicle), the process would terminate earlier with an appropriate error.

*[Insert communication_diagram_corrected.png here]*

---

## 10. UML Sequence Diagram

This sequence diagram models the same **Create Work Schedule** use case as the communication diagram above, but shows the interactions over time with activation bars to indicate when each object is processing.

The five participants are the same objects from the communication diagram, plus the DepotManager actor who initiates the process.

Key observations:
- The **<<create>>** stereotype is used when the DepotManager creates the WorkSchedule and Notification objects, indicating object instantiation.
- **validateDates()** is a self-call on the WorkSchedule object, which checks that the start date is at least 48 hours from now and the total duration does not exceed 72 hours. This is shown with a note for clarity.
- **assignDriver()** and **assignVehicle()** are self-calls on the DepotManager, reflecting that the manager is the one performing the assignment (the business responsibility sits with the manager).
- **Return messages** are shown with dashed arrows and descriptive labels (e.g. "scheduleCreated", "driverAssigned") to make the flow clear.
- The **isAvailable()** call to the Vehicle checks whether the vehicle is free for the requested date range before proceeding with the assignment.

**Assumption:** This models the success scenario where all dates are valid and all resources are available. Error handling (e.g. invalid dates) would involve alternative fragments (alt/opt) which are not shown here to keep the diagram focused.

*[Insert sequence_diagram_corrected.png here]*

---

## References

- Lecture slides and workshop materials for Object Oriented Systems Development.
- UML 2.5 Specification — Object Management Group (OMG).
- Fowler, M. (2003). *UML Distilled: A Brief Guide to the Standard Object Modeling Language*. Addison-Wesley.
