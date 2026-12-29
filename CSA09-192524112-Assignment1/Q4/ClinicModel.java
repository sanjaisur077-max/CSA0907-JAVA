import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;

public class ClinicModel {
    public static void main(String[] args) {
        Patient p = new Patient("P0001", "Ravi", 67, "9000000001");
        Patient q = new Patient("P0002", "Anu", 25);
        Doctor d = new Doctor("D01", "Meena", 45, "General", new BigDecimal("300.00"));
        Appointment a = new Appointment(101, p, d, LocalDateTime.of(2027, 1, 5, 9, 15));
        Bill b = new Bill(a);
        System.out.println(a.summary());
        System.out.println("Phone of " + q.getName() + ": " + q.getPhone());
        System.out.println("Bill: Rs. " + b.getAmount() + ", paid=" + b.isPaid());
        b.markPaid();
        System.out.println("After payment, paid=" + b.isPaid());
        try { new Patient("", "X", 20); }
        catch (IllegalArgumentException e) { System.out.println("Rejected: " + e.getMessage()); }
        try { new Patient("P0003", "Y", 200); }
        catch (IllegalArgumentException e) { System.out.println("Rejected: " + e.getMessage()); }
        try { b.markPaid(); }
        catch (IllegalStateException e) { System.out.println("Rejected: " + e.getMessage()); }
    }
}

class Person {
    private final String id;
    private final String name;
    private final int age;

    Person(String id, String name, int age) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("ID is blank");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name is blank");
        if (age < 0 || age > 120) throw new IllegalArgumentException("Invalid age " + age);
        this.id = id;
        this.name = name;
        this.age = age;
    }

    String getId()   { return id; }
    String getName() { return name; }
    int getAge()     { return age; }
}

class Patient extends Person {
    private final String phone;

    Patient(String id, String name, int age) {
        this(id, name, age, "NOT PROVIDED");       // constructor overloading with this(...)
    }

    Patient(String id, String name, int age, String phone) {
        super(id, name, age);                      // parent validates common fields
        this.phone = Objects.requireNonNull(phone, "phone");
    }

    String getPhone() { return phone; }
    boolean isSenior() { return getAge() >= 60; }
}

class Doctor extends Person {
    private final String specialisation;
    private final BigDecimal fee;

    Doctor(String id, String name, int age, String specialisation, BigDecimal fee) {
        super(id, name, age);
        if (specialisation == null || specialisation.isBlank())
            throw new IllegalArgumentException("Specialisation is blank");
        if (fee == null || fee.signum() < 0) throw new IllegalArgumentException("Invalid fee");
        this.specialisation = specialisation;
        this.fee = fee;
    }

    String getSpecialisation() { return specialisation; }
    BigDecimal getFee() { return fee; }
}

class Appointment {
    private final int token;
    private final Patient patient;
    private final Doctor doctor;
    private final LocalDateTime time;

    Appointment(int token, Patient patient, Doctor doctor, LocalDateTime time) {
        if (token <= 0) throw new IllegalArgumentException("Token must be positive");
        this.token = token;
        this.patient = Objects.requireNonNull(patient, "patient");
        this.doctor = Objects.requireNonNull(doctor, "doctor");
        this.time = Objects.requireNonNull(time, "time");
    }

    Doctor getDoctor() { return doctor; }
    Patient getPatient() { return patient; }

    String summary() {
        return "Token " + token + ": " + patient.getName() + " with Dr. " + doctor.getName()
                + " at " + time;
    }
}

class Bill {
    private final Appointment appointment;
    private final BigDecimal amount;
    private boolean paid;

    Bill(Appointment appointment) {
        this.appointment = Objects.requireNonNull(appointment, "appointment");
        BigDecimal fee = appointment.getDoctor().getFee();
        this.amount = appointment.getPatient().isSenior()
                ? fee.multiply(new BigDecimal("0.80")).setScale(2, java.math.RoundingMode.HALF_UP)
                : fee;
    }

    BigDecimal getAmount() { return amount; }
    boolean isPaid() { return paid; }

    void markPaid() {
        if (paid) throw new IllegalStateException("Bill already paid");
        paid = true;
    }
}
