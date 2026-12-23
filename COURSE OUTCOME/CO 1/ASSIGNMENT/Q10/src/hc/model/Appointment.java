package hc.model;

public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final int slot;
    private final ConsultationMode mode;

    public Appointment(Patient patient, Doctor doctor, int slot) {
        this(patient, doctor, slot, ConsultationMode.IN_PERSON);   // old callers keep working
    }

    public Appointment(Patient patient, Doctor doctor, int slot, ConsultationMode mode) {
        if (patient == null || doctor == null) throw new IllegalArgumentException("Patient and doctor are required");
        this.patient = patient; this.doctor = doctor; this.slot = slot; this.mode = mode;
    }

    public Patient getPatient() { return patient; }
    public Doctor getDoctor()   { return doctor; }
    public int getSlot()        { return slot; }
    public ConsultationMode getMode() { return mode; }

    @Override public String toString() {
        return patient.getName() + " with " + doctor.getName() + " at " + Doctor.slotTime(slot);
    }
}
