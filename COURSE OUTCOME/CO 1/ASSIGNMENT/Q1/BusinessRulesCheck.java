import java.util.HashSet;
import java.util.Set;

/** Q1 evidence: runs the business rules and assumptions stated in analysis.md. */
public class BusinessRulesCheck {
    static int priority(String category, int age) {
        if (category.equals("Emergency")) return 100;
        int base = category.equals("Appointment") ? 50 : 20;
        return base + (age >= 60 ? 20 : 0);
    }

    public static void main(String[] args) {
        System.out.println("Rule: priority (Emergency 100, Appointment 50, Walk-in 20, +20 if age >= 60)");
        String[] cats = { "Emergency", "Appointment", "Walk-in" };
        for (String c : cats)
            System.out.printf("  %-12s age 40 -> %3d    age 65 -> %3d%n", c, priority(c, 40), priority(c, 65));

        System.out.println("Rule: one unique token per patient per day");
        int next = 1;
        Set<Integer> issued = new HashSet<>();
        for (int i = 0; i < 5; i++) issued.add(next++);
        System.out.println("  Issued 5 tokens, unique tokens = " + issued.size());

        System.out.println("Rule: one doctor slot holds one appointment");
        boolean[] booked = new boolean[8];
        for (int attempt = 1; attempt <= 2; attempt++) {
            if (!booked[2]) { booked[2] = true; System.out.println("  Booking slot 2, attempt " + attempt + ": accepted"); }
            else System.out.println("  Booking slot 2, attempt " + attempt + ": rejected (conflict)");
        }

        System.out.println("Rule: age 0-120, fee not negative, ID not blank");
        int[] ages = { -1, 0, 120, 121 };
        for (int a : ages) System.out.println("  age " + a + " -> " + ((a >= 0 && a <= 120) ? "valid" : "invalid"));
        System.out.println("  fee -1 -> " + (-1 >= 0 ? "valid" : "invalid") + ", blank ID -> " + ("  ".isBlank() ? "invalid" : "valid"));
    }
}
