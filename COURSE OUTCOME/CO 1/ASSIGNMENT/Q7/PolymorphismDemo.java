import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

abstract class Patient {
    private final String id;
    private final int age;
    Patient(String id, int age) { this.id = id; this.age = age; }
    public final String getId() { return id; }               // final: identity cannot be changed by a subclass
    boolean isSenior() { return age >= 60; }
    abstract int calculatePriority();

    // compile-time polymorphism: overloaded methods chosen by the compiler from the argument list
    BigDecimal calculateFee(BigDecimal base) { return base; }
    BigDecimal calculateFee(BigDecimal base, int discountPercent) {
        return base.multiply(BigDecimal.valueOf(100 - discountPercent)).divide(BigDecimal.valueOf(100));
    }

    @Override public boolean equals(Object o) { return o instanceof Patient p && id.equals(p.id); }
    @Override public int hashCode() { return id.hashCode(); }
}

class WalkInPatient extends Patient {
    WalkInPatient(String id, int age) { super(id, age); }
    @Override int calculatePriority() { return 20 + (isSenior() ? 20 : 0); }
}
class AppointmentPatient extends Patient {
    AppointmentPatient(String id, int age) { super(id, age); }
    @Override int calculatePriority() { return 50 + (isSenior() ? 20 : 0); }
}
class EmergencyPatient extends Patient {
    EmergencyPatient(String id, int age) { super(id, age); }
    @Override int calculatePriority() { return 100; }
}

public class PolymorphismDemo {
    public static void main(String[] args) {
        Patient[] queue = { new WalkInPatient("P1", 34), new AppointmentPatient("P2", 67), new EmergencyPatient("P3", 45) };
        System.out.println("Runtime polymorphism (parent-type array):");
        for (Patient p : queue)
            System.out.println("  " + p.getId() + " " + p.getClass().getSimpleName() + " -> priority " + p.calculatePriority());

        System.out.println("Dynamic dispatch trace: queue[2].calculatePriority()");
        System.out.println("  static type = Patient, runtime type = " + queue[2].getClass().getSimpleName()
                + ", method executed = EmergencyPatient.calculatePriority() -> " + queue[2].calculatePriority());

        System.out.println("Compile-time overloading:");
        BigDecimal base = new BigDecimal("500.00");
        System.out.println("  calculateFee(base)      = " + queue[0].calculateFee(base));
        System.out.println("  calculateFee(base, 20)  = " + queue[0].calculateFee(base, 20));

        System.out.println("equals() and hashCode():");
        Set<Patient> set = new HashSet<>();
        set.add(new WalkInPatient("P1", 34));
        set.add(new WalkInPatient("P1", 34));                  // same ID -> equal -> not added twice
        set.add(new WalkInPatient("P2", 50));
        System.out.println("  Added 3 objects, 2 with ID P1 -> set size = " + set.size());
    }
}
