package hc.app;

import hc.model.*;
import hc.service.AppointmentService;
import java.math.BigDecimal;

public class Main {
    interface Action { void run(); }

    static void attempt(String label, Action action) {
        try { action.run(); System.out.println(label + " -> accepted"); }
        catch (IllegalArgumentException | IllegalStateException e) { System.out.println(label + " -> rejected: " + e.getMessage()); }
    }

    public static void main(String[] args) {
        Patient p = new Patient("P1", "Asha", 34);
        Doctor d = new Doctor("D1", new BigDecimal("500.00"));
        AppointmentService service = new AppointmentService();

        attempt("Valid age 35          ", () -> p.setAge(35));
        attempt("Invalid age -5        ", () -> p.setAge(-5));
        attempt("Invalid age 130       ", () -> p.setAge(130));
        attempt("Blank patient ID      ", () -> new Patient("  ", "X", 20));
        attempt("Negative fee -100     ", () -> d.setFee(new BigDecimal("-100")));
        attempt("Book slot 2           ", () -> service.bookAppointment(p, d, 2));
        attempt("Book slot 2 again     ", () -> service.bookAppointment(p, d, 2));
        System.out.println("Age after all attempts: " + p.getAge() + " (state stayed consistent)");
    }
}
