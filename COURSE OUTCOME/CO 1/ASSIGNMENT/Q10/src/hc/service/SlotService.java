package hc.service;

import hc.model.*;

public class SlotService {
    /** Returns the booked Appointment, or null when the doctor has no free slot. */
    public Appointment allocate(Doctor doctor, Patient patient, int preferredSlot) {
        return allocate(doctor, patient, preferredSlot, ConsultationMode.IN_PERSON);
    }

    public Appointment allocate(Doctor doctor, Patient patient, int preferredSlot, ConsultationMode mode) {
        if (preferredSlot < 0 || preferredSlot >= Doctor.SLOT_COUNT)
            throw new IllegalArgumentException("Preferred slot out of range");
        int start = (patient instanceof EmergencyPatient) ? 0 : preferredSlot;   // emergency takes the earliest slot
        for (int s = start; s < Doctor.SLOT_COUNT; s++) {
            if (doctor.isSlotFree(s)) {
                Appointment a = new Appointment(patient, doctor, s, mode);
                doctor.bookSlot(s, a);
                return a;
            }
        }
        return null;                                                              // no slot available
    }
}
