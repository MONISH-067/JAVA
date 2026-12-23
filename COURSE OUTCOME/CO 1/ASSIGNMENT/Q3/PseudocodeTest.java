import java.util.ArrayList;
import java.util.List;

/** Runs the Q3 pseudocode (AllocateSlot, SelectNextPatient, Priority) as Java and checks boundary cases. */
public class PseudocodeTest {
    static final int SLOT_COUNT = 8;
    enum Category { WALKIN, APPOINTMENT, EMERGENCY }

    static class P {
        final String id; final Category category; final int age; final int token; boolean cancelled;
        P(String id, Category c, int age, int token) { this.id = id; category = c; this.age = age; this.token = token; }
    }

    static int priority(P p) {
        int base;
        switch (p.category) {
            case EMERGENCY:   return 100;
            case APPOINTMENT: base = 50; break;
            default:          base = 20;
        }
        if (p.age >= 60) base += 20;
        return base;
    }

    static int allocateSlot(P[] schedule, List<P> waitingList, P patient, int preferredSlot) {
        if (preferredSlot < 0 || preferredSlot >= SLOT_COUNT) return -1;          // invalid slot
        int start = patient.category == Category.EMERGENCY ? 0 : preferredSlot;
        for (int slot = start; slot < SLOT_COUNT; slot++) {
            if (schedule[slot] == null) { schedule[slot] = patient; return slot; }
        }
        waitingList.add(patient);                                                  // no slot available
        return -1;
    }

    static P selectNext(List<P> queue) {
        if (queue.isEmpty()) return null;
        P best = null;
        for (P p : queue) {
            if (p.cancelled) continue;                                            // skip cancelled entries
            if (best == null || priority(p) > priority(best)) best = p;
            if (priority(best) == 100) break;                                     // first emergency has lowest token
        }
        if (best != null) queue.remove(best);
        return best;
    }

    static int pass = 0, fail = 0;
    static void check(String id, String what, String expected, String actual) {
        boolean ok = expected.equals(actual);
        if (ok) pass++; else fail++;
        System.out.printf("%-3s %-52s expected=%-6s actual=%-6s %s%n", id, what, expected, actual, ok ? "PASS" : "FAIL");
    }

    public static void main(String[] args) {
        P[] sched = new P[SLOT_COUNT];
        List<P> waiting = new ArrayList<>();
        check("A1", "Preferred slot 3 is free -> booked at 3", "3", String.valueOf(allocateSlot(sched, waiting, new P("P1", Category.WALKIN, 30, 1), 3)));
        check("A2", "Preferred slot 3 taken -> next free slot 4", "4", String.valueOf(allocateSlot(sched, waiting, new P("P2", Category.WALKIN, 30, 2), 3)));
        check("A3", "Emergency ignores preference -> earliest slot 0", "0", String.valueOf(allocateSlot(sched, waiting, new P("P3", Category.EMERGENCY, 30, 3), 6)));
        check("A4", "Boundary: preferred slot 7 (last) is valid", "7", String.valueOf(allocateSlot(sched, waiting, new P("P4", Category.WALKIN, 30, 4), 7)));
        check("A5", "Boundary: preferred slot -1 rejected", "-1", String.valueOf(allocateSlot(sched, waiting, new P("P5", Category.WALKIN, 30, 5), -1)));
        check("A6", "Boundary: preferred slot 8 rejected", "-1", String.valueOf(allocateSlot(sched, waiting, new P("P6", Category.WALKIN, 30, 6), 8)));
        for (int s = 0; s < SLOT_COUNT; s++) if (sched[s] == null) sched[s] = new P("F" + s, Category.WALKIN, 30, 100 + s);
        check("A7", "All slots full -> -1", "-1", String.valueOf(allocateSlot(sched, waiting, new P("P7", Category.WALKIN, 30, 7), 2)));
        check("A8", "Patient with no slot added to waiting list", "1", String.valueOf(waiting.size()));

        List<P> q = new ArrayList<>(List.of(new P("P1", Category.WALKIN, 34, 1), new P("P2", Category.APPOINTMENT, 67, 2), new P("P3", Category.EMERGENCY, 45, 3)));
        check("B1", "Emergency P3 is called first (priority 100)", "P3", selectNext(q).id);
        check("B2", "Then senior appointment P2 (priority 70)", "P2", selectNext(q).id);
        check("B3", "Then walk-in P1 (priority 20)", "P1", selectNext(q).id);
        check("B4", "Empty queue -> NONE", "null", String.valueOf(selectNext(q)));
        List<P> tie = new ArrayList<>(List.of(new P("T1", Category.WALKIN, 30, 1), new P("T2", Category.WALKIN, 30, 2)));
        check("B5", "Equal priority -> lower token first", "T1", selectNext(tie).id);
        P c = new P("C1", Category.EMERGENCY, 30, 1); c.cancelled = true;
        List<P> withCancelled = new ArrayList<>(List.of(c, new P("C2", Category.WALKIN, 30, 2)));
        check("B6", "Cancelled emergency skipped (continue)", "C2", selectNext(withCancelled).id);
        check("B7", "Walk-in age 59 priority 20, age 60 priority 40", "20/40",
              priority(new P("x", Category.WALKIN, 59, 1)) + "/" + priority(new P("y", Category.WALKIN, 60, 1)));
        System.out.println("\nTotal: " + (pass + fail) + "  Passed: " + pass + "  Failed: " + fail);
    }
}
