import java.math.BigDecimal;

interface Payable {
    BigDecimal amountDue();
    default String describeDue() { return "Amount due: Rs " + format(amountDue()); }      // default method
    static String format(BigDecimal amount) { return amount.setScale(2).toPlainString(); } // static method
}

interface Notifiable {
    void notifyPatient(String message);
}

abstract class Patient {
    private final String name;
    Patient(String name) { this.name = name; }
    String getName() { return name; }
    abstract int calculatePriority();                          // every category must define its own
    String summary() { return getName() + " (priority " + calculatePriority() + ")"; }   // shared code
}

class AppointmentPatient extends Patient implements Payable, Notifiable {   // two interfaces
    private final BigDecimal fee;
    AppointmentPatient(String name, BigDecimal fee) { super(name); this.fee = fee; }
    int calculatePriority() { return 50; }
    public BigDecimal amountDue() { return fee; }
    public void notifyPatient(String message) { System.out.println("  SMS to " + getName() + ": " + message); }
}

class EmergencyPatient extends Patient implements Payable {                 // only Payable
    EmergencyPatient(String name) { super(name); }
    int calculatePriority() { return 100; }
    public BigDecimal amountDue() { return new BigDecimal("0"); }           // treated first, billed later
}

public class AbstractionDemo {
    public static void main(String[] args) {
        AppointmentPatient a = new AppointmentPatient("Kumar", new BigDecimal("500"));
        EmergencyPatient e = new EmergencyPatient("Ravi");
        System.out.println(a.summary());
        System.out.println(e.summary());
        a.notifyPatient("Your token is 2. Please arrive at 10:30.");
        Payable[] payables = { a, e };                                       // programme to the interface
        for (Payable p : payables) System.out.println("  " + p.describeDue());
        System.out.println("AppointmentPatient implements Payable: " + (a instanceof Payable)
                + ", Notifiable: " + (a instanceof Notifiable));
        System.out.println("EmergencyPatient implements Notifiable: " + (e instanceof Notifiable));
    }
}
