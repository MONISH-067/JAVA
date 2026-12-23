abstract class Patient {
    private final String id;
    private final String name;
    private final int age;
    Patient(String id, String name, int age) {
        this.id = id; this.name = name; this.age = age;
        System.out.println("  Patient constructor runs for " + name);
    }
    String getName() { return name; }
    boolean isSenior() { return age >= 60; }
    abstract int calculatePriority();
    abstract String category();
}

class WalkInPatient extends Patient {
    WalkInPatient(String id, String name, int age) {
        super(id, name, age);
        System.out.println("  WalkInPatient constructor runs");
    }
    int calculatePriority() { return 20 + (isSenior() ? 20 : 0); }
    String category() { return "Walk-in"; }
}

class AppointmentPatient extends Patient {
    private final String slotTime;                            // specialised field
    AppointmentPatient(String id, String name, int age, String slotTime) {
        super(id, name, age);
        this.slotTime = slotTime;
        System.out.println("  AppointmentPatient constructor runs");
    }
    int calculatePriority() { return 50 + (isSenior() ? 20 : 0); }
    String category() { return "Appointment (" + slotTime + ")"; }
}

class EmergencyPatient extends Patient {
    private final String reason;                              // specialised field
    EmergencyPatient(String id, String name, int age, String reason) {
        super(id, name, age);
        this.reason = reason;
        System.out.println("  EmergencyPatient constructor runs");
    }
    int calculatePriority() { return 100; }
    String category() { return "Emergency (" + reason + ")"; }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        System.out.println("Constructor execution order:");
        Patient w = new WalkInPatient("P1", "Asha", 34);
        Patient a = new AppointmentPatient("P2", "Kumar", 67, "10:30");
        Patient e = new EmergencyPatient("P3", "Ravi", 45, "Chest pain");
        System.out.println("Inherited + specialised behaviour:");
        for (Patient p : new Patient[] { w, a, e })
            System.out.println("  " + p.getName() + " -> " + p.category() + ", priority " + p.calculatePriority());
    }
}
