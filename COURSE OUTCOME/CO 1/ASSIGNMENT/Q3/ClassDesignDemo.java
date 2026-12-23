import java.math.BigDecimal;
import java.time.LocalDateTime;

class Patient {
    private final String id;
    private final String name;
    private final int age;

    Patient(String id, String name, int age) {                    // main constructor: validates
        if (id == null || id.isBlank())     throw new IllegalArgumentException("ID must not be blank");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name must not be blank");
        if (age < 0 || age > 120)           throw new IllegalArgumentException("Age must be 0-120");
        this.id = id; this.name = name; this.age = age;
    }
    Patient(String id, String name) {                             // overloaded: age unknown -> default 30
        this(id, name, 30);                                       // 'this' reuses the validating constructor
    }
    String getId() { return id; }
    String getName() { return name; }
    int getAge() { return age; }
}

class EmergencyPatient extends Patient {
    private final String reason;
    EmergencyPatient(String id, String name, int age, String reason) {
        super(id, name, age);                                     // 'super' runs the parent validation first
        if (reason == null || reason.isBlank()) throw new IllegalArgumentException("Reason is required");
        this.reason = reason;
    }
    String getReason() { return reason; }
}

class Doctor {
    private final String name;
    private final String specialisation;
    private final BigDecimal fee;
    Doctor(String name, String specialisation, BigDecimal fee) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Doctor name is required");
        if (fee == null || fee.signum() < 0) throw new IllegalArgumentException("Fee must not be negative");
        this.name = name; this.specialisation = specialisation; this.fee = fee;
    }
    String getName() { return name; }
    BigDecimal getFee() { return fee; }
    String getSpecialisation() { return specialisation; }
}

class Appointment {
    private final Patient patient;                                // Appointment HAS-A Patient and Doctor
    private final Doctor doctor;
    private final LocalDateTime time;
    Appointment(Patient patient, Doctor doctor, LocalDateTime time) {
        if (patient == null || doctor == null || time == null) throw new IllegalArgumentException("Patient, doctor and time are required");
        this.patient = patient; this.doctor = doctor; this.time = time;
    }
    Patient getPatient() { return patient; }
    Doctor getDoctor() { return doctor; }
    LocalDateTime getTime() { return time; }
}

class Bill {
    private final Appointment appointment;                        // Bill HAS-A Appointment
    private final BigDecimal amount;
    Bill(Appointment appointment) {
        if (appointment == null) throw new IllegalArgumentException("Appointment is required");
        this.appointment = appointment;
        this.amount = appointment.getDoctor().getFee();
    }
    BigDecimal getAmount() { return amount; }
    Appointment getAppointment() { return appointment; }
}

public class ClassDesignDemo {
    public static void main(String[] args) {
        Patient p1 = new Patient("P1", "Asha", 34);
        Patient p2 = new Patient("P2", "Kumar");                  // overloaded constructor
        EmergencyPatient p3 = new EmergencyPatient("P3", "Ravi", 45, "Chest pain");
        Doctor dr = new Doctor("Dr. Rao", "General", new BigDecimal("500.00"));
        Appointment ap = new Appointment(p1, dr, LocalDateTime.of(2026, 12, 23, 10, 0));
        Bill bill = new Bill(ap);
        System.out.println("Created: " + p1.getName() + " (" + p1.getAge() + "), " + p2.getName() + " (default age " + p2.getAge() + "), "
                + p3.getName() + " (" + p3.getReason() + ")");
        System.out.println("Bill for " + bill.getAppointment().getPatient().getName() + ": Rs " + bill.getAmount());

        System.out.println("--- Invalid objects are rejected ---");
        try { new Patient(" ", "X", 20); } catch (IllegalArgumentException e) { System.out.println("Blank ID      -> " + e.getMessage()); }
        try { new Patient("P9", "X", 200); } catch (IllegalArgumentException e) { System.out.println("Age 200       -> " + e.getMessage()); }
        try { new Doctor("Dr. Y", "ENT", new BigDecimal("-10")); } catch (IllegalArgumentException e) { System.out.println("Negative fee  -> " + e.getMessage()); }
        try { new Appointment(p1, null, LocalDateTime.now()); } catch (IllegalArgumentException e) { System.out.println("No doctor     -> " + e.getMessage()); }
        try { new EmergencyPatient("P4", "Z", 30, ""); } catch (IllegalArgumentException e) { System.out.println("No reason     -> " + e.getMessage()); }
    }
}
