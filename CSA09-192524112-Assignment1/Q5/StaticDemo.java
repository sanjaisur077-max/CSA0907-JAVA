import java.util.concurrent.atomic.AtomicInteger;

public class StaticDemo {
    static class SharedToken {
        private static int next = 0;                    // one copy for the whole JVM
        static int issue() { return ++next; }
    }

    static class Branch {
        private static final AtomicInteger registered = new AtomicInteger();  // all branches
        private final String code;
        private final AtomicInteger tokens = new AtomicInteger();             // one per branch

        Branch(String code) { this.code = code; }

        String register() {
            registered.incrementAndGet();
            return code + "-" + String.format("%03d", tokens.incrementAndGet());
        }

        static int totalRegistered() { return registered.get(); }
    }

    public static void main(String[] args) {
        System.out.println("Static token, North: " + SharedToken.issue());
        System.out.println("Static token, South: " + SharedToken.issue());

        Branch north = new Branch("N");
        Branch south = new Branch("S");
        System.out.println(north.register());
        System.out.println(south.register());
        System.out.println(north.register());
        System.out.println("Total registered: " + Branch.totalRegistered());

        Branch alias = north;                            // two references, one object
        north = null;
        System.out.println("Still reachable through alias: " + alias.register());
        alias = null;                                    // now eligible for garbage collection
        System.out.println("Static count survives: " + Branch.totalRegistered());
    }
}
