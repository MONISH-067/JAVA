import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;

public class DataRepresentation {
    enum PaymentStatus { PENDING, PAID, WAIVED }

    public static void main(String[] args) {
        // ---- Sample record using the chosen data types ----
        String patientId = "P001";                                  // String: IDs can hold letters
        int age = 67;                                               // int: whole number, validated 0-120
        LocalDateTime appointment = LocalDateTime.of(2026, 12, 23, 10, 30);
        int tokenNumber = 12;                                       // int: resets every day
        BigDecimal fee = new BigDecimal("500.00");                  // BigDecimal: exact money
        PaymentStatus status = PaymentStatus.PENDING;               // enum: fixed set of values
        System.out.println("Patient " + patientId + ", age " + age + ", " + appointment
                + ", token " + tokenNumber + ", fee Rs " + fee + ", " + status);

        // ---- Arrays: doctors, slots and a jagged waiting list ----
        String[] doctors = { "Dr. Rao", "Dr. Iyer", "Dr. Khan" };
        boolean[][] slotBooked = new boolean[doctors.length][8];     // [doctor][slot]
        slotBooked[0][2] = true;                                     // Dr. Rao, 10:00 booked
        slotBooked[1][0] = true;
        int[][] waiting = new int[doctors.length][];                 // jagged: each doctor has a different queue length
        waiting[0] = new int[] { 5, 9 };
        waiting[1] = new int[] { 7 };
        waiting[2] = new int[0];
        for (int d = 0; d < doctors.length; d++) {
            System.out.println(doctors[d] + " | booked slots: " + countTrue(slotBooked[d])
                    + " | waiting tokens: " + Arrays.toString(waiting[d]));
        }

        // ---- Validation and type conversion ----
        for (String input : new String[] { "67", "abc", "150", "-4" }) {
            try {
                int a = Integer.parseInt(input);                     // String -> int conversion
                if (a < 0 || a > 120) throw new IllegalArgumentException("out of range 0-120");
                System.out.println("Age input '" + input + "' accepted");
            } catch (NumberFormatException e) {
                System.out.println("Age input '" + input + "' rejected: not a number");
            } catch (IllegalArgumentException e) {
                System.out.println("Age input '" + input + "' rejected: " + e.getMessage());
            }
        }
        double widened = age;                                        // implicit widening int -> double
        int narrowed = (int) 499.99;                                 // explicit narrowing loses .99
        System.out.println("Widening 67 -> " + widened + " | Narrowing (int)499.99 -> " + narrowed);

        // ---- Precision risk (double) and overflow risk (int) ----
        System.out.println("double: 0.1 + 0.2 = " + (0.1 + 0.2));
        System.out.println("BigDecimal: 0.10 + 0.20 = " + new BigDecimal("0.10").add(new BigDecimal("0.20")));
        int maxToken = Integer.MAX_VALUE;
        System.out.println("int overflow: MAX_VALUE + 1 = " + (maxToken + 1));
        try { Math.addExact(maxToken, 1); }
        catch (ArithmeticException e) { System.out.println("Math.addExact detects it: " + e.getMessage()); }
    }

    static int countTrue(boolean[] row) {
        int c = 0;
        for (boolean b : row) if (b) c++;
        return c;
    }
}
