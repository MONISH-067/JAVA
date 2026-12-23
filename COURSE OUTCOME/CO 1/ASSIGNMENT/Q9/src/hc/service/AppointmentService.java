package hc.service;

import hc.model.Doctor;
import hc.model.Patient;

public class AppointmentService {
    private int bookings = 0;                                   // private: internal counter

    public void bookAppointment(Patient patient, Doctor doctor, int slot) {
        doctor.book(slot);                                      // throws if the slot is already taken
        bookings++;
    }
    protected int getBookings() { return bookings; }            // protected: for subclasses of the service
}
