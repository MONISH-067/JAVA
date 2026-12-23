# Q1 – Analyse the Problem and Identify Objects

## Inputs and outputs

- **Inputs:** patient details (ID, name, age, category), doctor details (specialisation, fee), preferred slot, emergency flag, payment.
- **Outputs:** token number, booked slot, queue call order, bill, daily summary.


## Candidate classes, responsibilities and justification

| Class | Responsibility | Why it is required |
|---|---|---|
| Patient (abstract) | Holds ID, name, age, token; defines calculatePriority() | All patients share data and need a priority |
| WalkInPatient, AppointmentPatient, EmergencyPatient | Give the priority for their own category | Priority rules differ by category; a new category is a new subclass |
| Doctor | Holds name, specialisation, fee and the slot schedule | Fee and schedule belong to the doctor, not the patient |
| Appointment | Links one patient, one doctor and one slot | A booking is its own fact and is used for conflict checks |
| Bill | Holds the amount and payment status | A bill exists after the visit and has its own status |
| Services (Token, Slot, Queue, Billing, Summary) | Perform the operations: issue token, book slot, call next, bill, summarise | Keeps rules out of the data classes so rules can change without editing tested entities |


## Entities, attributes and operations

- **Entities (become classes):** Patient, Doctor, Appointment, Bill.
- **Attributes (data of an entity):** age, fee, slot number, token number, payment status.
- **Operations (behaviour):** register patient, allocate token, book slot, call next patient, generate bill, daily summary.


## Business rules

- Every patient gets one unique token per day, in order of registration.
- Priority: Emergency 100, Appointment 50, Walk-in 20; senior citizens (age 60 or more) get +20, except emergency which is already highest.
- Equal priority: the lower token is served first.
- One doctor slot can hold only one appointment.
- ID must not be blank, age must be 0–120, fee must not be negative.


## Assumptions

- **Token uniqueness:** one token sequence for the whole centre per day, issued from a single synchronised counter.
- **Appointment conflicts:** the same doctor and slot cannot be booked twice; if the preferred slot is taken the next free slot is used; if none is free the patient waits.
- **Emergency handling:** an emergency patient is never refused; he or she gets the earliest free slot and is called first.


## Evidence: the rules checked by a program
