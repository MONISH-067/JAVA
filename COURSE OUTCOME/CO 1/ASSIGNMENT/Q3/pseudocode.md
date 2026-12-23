# Q3 – Decision and Iteration Logic

Pseudocode for (a) slot allocation and (b) next-patient selection, with the priority helper.

```
ALGORITHM AllocateSlot(doctor, patient, preferredSlot)
INPUT : doctor, patient, preferredSlot (0 to SLOT_COUNT-1)
OUTPUT: booked slot number, or -1 when no slot is available
BEGIN
    IF preferredSlot < 0 OR preferredSlot >= SLOT_COUNT THEN
        REPORT error "slot out of range"
        RETURN -1
    END IF
    IF patient.category = EMERGENCY THEN
        start <- 0                         // emergency takes the earliest free slot
    ELSE
        start <- preferredSlot
    END IF
    FOR slot <- start TO SLOT_COUNT - 1 DO
        IF doctor.schedule[slot] is empty THEN
            doctor.schedule[slot] <- patient
            RETURN slot
        END IF
    END FOR
    ADD patient TO waitingList             // no slot available
    RETURN -1
END
```

```
ALGORITHM SelectNextPatient(waitingQueue)          // queue is kept in token order
INPUT : waitingQueue
OUTPUT: the patient to call, or NONE
BEGIN
    IF waitingQueue is empty THEN
        RETURN NONE
    END IF
    best <- NONE
    FOR EACH patient IN waitingQueue DO
        IF patient.status = CANCELLED THEN
            CONTINUE                       // skip this entry, keep looping
        END IF
        IF best = NONE OR Priority(patient) > Priority(best) THEN
            best <- patient
        END IF
        IF Priority(best) = 100 THEN
            BREAK                          // first emergency has the lowest token
        END IF
    END FOR
    IF best <> NONE THEN
        REMOVE best FROM waitingQueue
    END IF
    RETURN best
END

ALGORITHM Priority(patient)
BEGIN
    SWITCH patient.category
        CASE EMERGENCY  : RETURN 100
        CASE APPOINTMENT: base <- 50
        CASE WALKIN     : base <- 20
    END SWITCH
    IF patient.age >= 60 THEN
        base <- base + 20
    END IF
    RETURN base
END
```


## Use of control statements

| Statement | Where used | Reason |
|---|---|---|
| if–else | Slot free? Emergency or not? Senior or not? | Chooses between two paths |
| switch | Priority(): category to base priority | One value out of several fixed categories |
| break | SelectNextPatient: stop at the first emergency | Nothing can beat priority 100, so the rest need not be checked |
| continue | Skip cancelled entries | Ignores one entry without ending the whole loop |
| return | AllocateSlot returns the first free slot; SelectNextPatient returns the result | Ends the algorithm immediately with the answer |


## Boundary conditions, termination and no-slot action

- **Boundaries:** slots 0 and 7 are valid, −1 and 8 are rejected; an empty queue returns NONE; equal priority keeps the earlier (lower-token) patient because the test uses > and not >=.
- **Loop termination:** the slot loop moves forward one slot each pass and stops at the last slot; the queue loop visits each entry once.
- **Priority rules:** Emergency 100, Appointment 50, Walk-in 20, +20 for age 60 or more.
- **No slot available:** the patient is added to the waiting list and −1 is returned (the Java version returns null).


## Evidence: the pseudocode run as Java

q3/PseudocodeTest.java implements the three algorithms and checks normal, boundary and no-slot cases (15 of 15 pass). The same logic is also used in q10 (SlotService, QueueService).
