package hc.model;

public class EmergencyPatient extends Patient {
    public static final int MAX_PRIORITY = 100;
    public EmergencyPatient(String id, String name, int age) { super(id, name, age); }
    @Override public int calculatePriority() { return MAX_PRIORITY; }
    @Override public String getCategory()    { return "Emergency"; }
}
