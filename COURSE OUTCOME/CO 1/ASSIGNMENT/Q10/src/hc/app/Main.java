package hc.app;

import hc.model.*;
import hc.service.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        TokenService.reset();
        RegistrationService reg = new RegistrationService();
        SlotService slots = new SlotService();
        QueueService queue = new QueueService();
        BillingService billing = new BillingService();

        Doctor dr = new Doctor("D1", "Dr. Rao", "General", new BigDecimal("500.00"));

        List<Patient> incoming = new ArrayList<>();
        String path = args.length > 0 ? args[0] : "input/patients.csv";     // input data file
        try {
            List<String> lines = java.nio.file.Files.readAllLines(java.nio.file.Path.of(path));
            for (String line : lines.subList(1, lines.size())) {          // line 0 is the header
                String[] f = line.split(",");
                int age = Integer.parseInt(f[3].trim());
                switch (f[0].trim()) {
                    case "WALKIN"      -> incoming.add(new WalkInPatient(f[1], f[2], age));
                    case "APPOINTMENT" -> incoming.add(new AppointmentPatient(f[1], f[2], age));
                    case "EMERGENCY"   -> incoming.add(new EmergencyPatient(f[1], f[2], age));
                    default -> System.out.println("Skipped unknown category: " + f[0]);
                }
            }
        } catch (java.io.IOException e) {
            System.out.println("Cannot read " + path + ": " + e.getMessage());
            return;
        }

        List<Appointment> appts = new ArrayList<>();
        System.out.println("--- Registration and appointment allocation ---");
        for (Patient p : incoming) {
            reg.register(p);
            queue.add(p);
            Appointment a = slots.allocate(dr, p, 2);
            if (a != null) appts.add(a);
            System.out.println(p + " -> " + (a == null ? "no slot" : a));
        }

        System.out.println("--- Queue order (priority, then token) ---");
        List<Bill> bills = new ArrayList<>();
        Patient next;
        while ((next = queue.next()) != null) {
            System.out.println("Call: " + next + " priority " + next.calculatePriority());
            for (Appointment a : appts) {
                if (a.getPatient().equals(next)) {
                    Bill b = billing.generate(a);
                    b.pay();
                    bills.add(b);
                    System.out.println("   Bill Rs " + b.getAmount() + " " + b.getStatus());
                }
            }
        }
        System.out.println("--- Daily summary ---");
        System.out.println(new SummaryService().dailySummary(reg.all(), appts, bills, queue.size()));
    }
}
