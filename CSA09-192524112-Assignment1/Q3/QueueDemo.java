public class QueueDemo {
    static final int NO_SLOT = -1;

    static int allocateSlot(String[] slots, String patientId) {
        if (slots == null || patientId == null || patientId.isBlank()) return NO_SLOT;
        boolean duplicate = false;
        for (String s : slots) {
            if (patientId.equals(s)) {                    // already booked with this doctor
                duplicate = true;
                break;
            }
        }
        if (duplicate) return NO_SLOT;
        for (int i = 0; i < slots.length; i++) {
            if (slots[i] != null) continue;               // skip occupied slot
            slots[i] = patientId;
            return i;
        }
        return NO_SLOT;
    }

    static int priority(String category, int age) {
        int base = switch (category) {
            case "EMERGENCY" -> 3;
            case "APPOINTMENT" -> 1;
            case "WALKIN" -> 0;
            default -> throw new IllegalArgumentException("Unknown category: " + category);
        };
        return (base < 2 && age >= 60) ? 2 : base;
    }

    static int selectNext(int[] token, String[] category, int[] age, int count) {
        int best = -1, bestPriority = -1;
        for (int i = 0; i < count; i++) {
            int p = priority(category[i], age[i]);
            if (p > bestPriority || (p == bestPriority && token[i] < token[best])) {
                best = i;
                bestPriority = p;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        String[] slots = new String[2];
        System.out.println("P0001 -> slot " + allocateSlot(slots, "P0001"));
        System.out.println("P0001 again -> " + allocateSlot(slots, "P0001"));
        System.out.println("P0002 -> slot " + allocateSlot(slots, "P0002"));
        System.out.println("P0003 (full) -> " + allocateSlot(slots, "P0003"));
        System.out.println("No slots at all -> " + allocateSlot(new String[0], "P0004"));

        int[] token = {1, 2, 3, 4, 5};
        String[] category = {"WALKIN", "APPOINTMENT", "WALKIN", "EMERGENCY", "EMERGENCY"};
        int[] age = {30, 45, 72, 50, 8};
        int count = token.length;
        System.out.print("Service order (tokens):");
        while (count > 0) {
            int i = selectNext(token, category, age, count);
            System.out.print(" " + token[i]);
            token[i] = token[count - 1];
            category[i] = category[count - 1];
            age[i] = age[count - 1];
            count--;
        }
        System.out.println();
        System.out.println("Empty queue -> " + selectNext(token, category, age, 0));
    }
}
