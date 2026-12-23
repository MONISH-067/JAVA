package hc.test;

import hc.model.*;
import hc.service.*;
import java.math.BigDecimal;

public class TestRunner {
    static int pass = 0, fail = 0;

    static void check(String id, String type, String what, String expected, String actual) {
        boolean ok = expected.equals(actual);
        if (ok) pass++; else fail++;
        System.out.printf("%-4s %-9s %-46s %-22s %-22s %s%n", id, type, what, expected, actual, ok ? "PASS" : "FAIL");
    }

    static String tryRun(Runnable r) {
        try { r.run(); return "accepted"; }
        catch (IllegalArgumentException | IllegalStateException e) { return "rejected"; }
    }

    public static void main(String[] args) {
        System.out.printf("%-4s %-9s %-46s %-22s %-22s %s%n", "ID", "Type", "Test case", "Expected", "Actual", "Result");
        TokenService.reset();
        RegistrationService reg = new RegistrationService();
        SlotService slots = new SlotService();
        BillingService billing = new BillingService();
        Doctor dr = new Doctor("D1", "Dr. Rao", "General", new BigDecimal("500.00"));

        // ---- Normal ----
        Patient w = reg.register(new WalkInPatient("P1", "Asha", 34));
        check("T1", "Normal", "Register walk-in gets token 1", "1", String.valueOf(w.getToken()));
        Patient a = reg.register(new AppointmentPatient("P2", "Kumar", 40));
        check("T2", "Normal", "Second patient gets token 2", "2", String.valueOf(a.getToken()));
        Appointment ap = slots.allocate(dr, a, 3);
        check("T3", "Normal", "Allocate preferred slot 3", "3", String.valueOf(ap.getSlot()));
        QueueService q = new QueueService();
        Patient e = reg.register(new EmergencyPatient("P3", "Ravi", 30));
        q.add(w); q.add(a); q.add(e);
        check("T4", "Normal", "Emergency patient is called first", "P3", q.next().getId());
        check("T5", "Normal", "Appointment patient before walk-in", "P2", q.next().getId());
        Bill b = billing.generate(ap);
        check("T6", "Normal", "Bill equals doctor fee", "500.00", b.getAmount().toPlainString());
        b.pay();
        check("T7", "Normal", "Bill status after payment", "PAID", b.getStatus().toString());

        // ---- Boundary ----
        check("T8", "Boundary", "Age 120 accepted", "accepted", tryRun(() -> new WalkInPatient("B1", "Old", 120)));
        check("T9", "Boundary", "Age 121 rejected", "rejected", tryRun(() -> new WalkInPatient("B2", "Old", 121)));
        check("T10", "Boundary", "Age 60 is senior (priority 40)", "40", String.valueOf(new WalkInPatient("B3", "S", 60).calculatePriority()));
        check("T11", "Boundary", "Age 59 not senior (priority 20)", "20", String.valueOf(new WalkInPatient("B4", "S", 59).calculatePriority()));
        Doctor full = new Doctor("D2", "Dr. Full", "ENT", new BigDecimal("400.00"));
        Appointment last = null;
        for (int i = 0; i < Doctor.SLOT_COUNT; i++) last = slots.allocate(full, new WalkInPatient("F" + i, "X", 30), 0);
        check("T12", "Boundary", "All 8 slots booked, 9th gets no slot", "null",
              String.valueOf(slots.allocate(full, new WalkInPatient("F9", "X", 30), 0)));

        // ---- Invalid ----
        check("T13", "Invalid", "Blank patient ID rejected", "rejected", tryRun(() -> new WalkInPatient(" ", "X", 30)));
        check("T14", "Invalid", "Negative doctor fee rejected", "rejected", tryRun(() -> dr.setFee(new BigDecimal("-1"))));
        check("T15", "Invalid", "Double-booking same slot rejected", "rejected", tryRun(() -> dr.bookSlot(3, ap)));
        check("T16", "Invalid", "next() on empty queue returns null", "null", String.valueOf(new QueueService().next()));

        // ---- New requirement: tele-consultation and subsidised fee ----
        Doctor td = new Doctor("D3", "Dr. Tele", "General", new BigDecimal("500.00"));
        Patient tp = new AppointmentPatient("N1", "Tara", 35);
        Appointment tele = slots.allocate(td, tp, 1, ConsultationMode.TELE);
        check("T17", "New", "Tele appointment books a slot in TELE mode", "TELE@1", tele.getMode() + "@" + tele.getSlot());
        check("T18", "New", "Tele fee = 75% of 500.00", "375.00", billing.generate(tele).getAmount().toPlainString());
        Patient sp = new WalkInPatient("N2", "Sita", 65);
        sp.setSubsidyEligible(true);
        Appointment inPerson = slots.allocate(td, sp, 4);
        check("T19", "New", "Subsidised in-person fee = 50% of 500.00", "250.00", billing.generate(inPerson).getAmount().toPlainString());
        Patient tsp = new WalkInPatient("N3", "Uma", 70);
        tsp.setSubsidyEligible(true);
        Appointment both = slots.allocate(td, tsp, 5, ConsultationMode.TELE);
        check("T20", "New", "Tele + subsidy = 500 x 0.75 x 0.50", "187.50", billing.generate(both).getAmount().toPlainString());
        Appointment normal = slots.allocate(td, new WalkInPatient("N4", "Vik", 30), 6);
        check("T21", "New", "Non-eligible in-person fee unchanged", "500.00", billing.generate(normal).getAmount().toPlainString());

        System.out.println("\nTotal: " + (pass + fail) + "   Passed: " + pass + "   Failed: " + fail);
    }
}
