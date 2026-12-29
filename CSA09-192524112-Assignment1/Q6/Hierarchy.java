public class Hierarchy {
    static abstract class Patient {
        private final String id;
        private final int age;

        Patient(String id, int age) {
            if (id == null || id.isBlank() || age < 0 || age > 120)
                throw new IllegalArgumentException("Invalid patient");
            this.id = id;
            this.age = age;
            System.out.println("  1. Patient constructor");
        }

        String getId() { return id; }
        int basePriority() { return 0; }
        int priority() { return age >= 60 ? Math.max(2, basePriority()) : basePriority(); }
    }

    static class WalkInPatient extends Patient {
        private final String arrivalTime;
        WalkInPatient(String id, int age, String arrivalTime) {
            super(id, age);
            this.arrivalTime = arrivalTime;
            System.out.println("  2. WalkInPatient constructor");
        }
    }

    static class AppointmentPatient extends Patient {
        private final String slot;
        AppointmentPatient(String id, int age, String slot) {
            super(id, age);
            this.slot = slot;
            System.out.println("  2. AppointmentPatient constructor");
        }
        @Override int basePriority() { return 1; }
    }

    static class EmergencyPatient extends Patient {
        private final String condition;
        EmergencyPatient(String id, int age, String condition) {
            super(id, age);
            this.condition = condition;
            System.out.println("  2. EmergencyPatient constructor");
        }
        @Override int basePriority() { return 3; }
    }

    public static void main(String[] args) {
        Patient[] list = new Patient[3];
        System.out.println("Creating walk-in:");
        list[0] = new WalkInPatient("P0001", 30, "09:05");
        System.out.println("Creating appointment:");
        list[1] = new AppointmentPatient("P0002", 65, "09:15");
        System.out.println("Creating emergency:");
        list[2] = new EmergencyPatient("P0003", 40, "chest pain");
        for (Patient p : list)
            System.out.println(p.getId() + " " + p.getClass().getSimpleName() + " priority=" + p.priority());
    }
}
