import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DataDemo {
    enum PaymentStatus { PENDING, PAID, WAIVED }

    static int parseAge(String text) {
        try {
            int age = Integer.parseInt(text.trim());
            if (age < 0 || age > 120) throw new IllegalArgumentException("Age out of range: " + age);
            return age;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Age is not a whole number: " + text);
        }
    }

    public static void main(String[] args) {
        String[] doctors = {"Dr. Meena (General)", "Dr. Arun (Cardiology)", "Dr. Farah (Paediatrics)"};
        String[][] slots = {
            {"09:00", "09:15", "09:30", "09:45"},
            {"10:00", "10:30"},
            {"11:00", "11:20", "11:40"}
        };
        String[][] booked = new String[doctors.length][];
        for (int i = 0; i < doctors.length; i++) booked[i] = new String[slots[i].length];
        booked[0][0] = "P0001";
        booked[1][1] = "P0002";

        for (int i = 0; i < doctors.length; i++) {
            System.out.print(doctors[i] + " :");
            for (int j = 0; j < slots[i].length; j++)
                System.out.print(" " + slots[i][j] + "=" + (booked[i][j] == null ? "FREE" : booked[i][j]));
            System.out.println();
        }

        int[][] waiting = { {3, 5}, {4}, {} };      // waiting tokens for each doctor
        for (int i = 0; i < doctors.length; i++)
            System.out.println("Waiting for " + doctors[i] + ": " + java.util.Arrays.toString(waiting[i]));

        for (String input : new String[]{"67", "-4", "abc"}) {
            try { System.out.println("Age accepted: " + parseAge(input)); }
            catch (IllegalArgumentException e) { System.out.println("Rejected: " + e.getMessage()); }
        }

        try {
            DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            System.out.println("Appointment: " + LocalDateTime.parse("2027-01-05 09:15", f));
            LocalDateTime.parse("2027-13-05 09:15", f);
        } catch (DateTimeParseException e) {
            System.out.println("Rejected: invalid date/time");
        }

        System.out.println("double 0.1 + 0.2 = " + (0.1 + 0.2));
        System.out.println("BigDecimal 0.1 + 0.2 = " + new BigDecimal("0.1").add(new BigDecimal("0.2")));
        System.out.println("int overflow: MAX_VALUE + 1 = " + (Integer.MAX_VALUE + 1));
        try { Math.addExact(Integer.MAX_VALUE, 1); }
        catch (ArithmeticException e) { System.out.println("addExact detected: " + e.getMessage()); }
        System.out.println("Payment status: " + PaymentStatus.PENDING);
    }
}
