package hc.model;

public class AppointmentPatient extends Patient {
    public AppointmentPatient(String id, String name, int age) { super(id, name, age); }
    @Override public int calculatePriority() { return 50 + (isSenior() ? 20 : 0); }
    @Override public String getCategory()    { return "Appointment"; }
}
