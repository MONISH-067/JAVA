import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;

class Patient {
    private static int registeredCount = 0;          // belongs to the class
    private static int nextToken = 1;                // token sequence belongs to the class
    private final String name;
    private final int token;

    Patient(String name) {
        this.name = name;
        this.token = takeToken();
        increment();
    }
    private static synchronized int takeToken() { return nextToken++; }
    private static synchronized void increment() { registeredCount++; }
    static synchronized int getRegisteredCount() { return registeredCount; }
    int getToken() { return token; }
    String getName() { return name; }
}

public class StaticLifeCycleDemo {
    public static void main(String[] args) throws Exception {
        // Two "branches" registering at the same time in one JVM
        Set<Integer> tokens = java.util.Collections.synchronizedSet(new HashSet<>());
        Runnable branchA = () -> { for (int i = 0; i < 50; i++) tokens.add(new Patient("A" + i).getToken()); };
        Runnable branchB = () -> { for (int i = 0; i < 50; i++) tokens.add(new Patient("B" + i).getToken()); };
        Thread a = new Thread(branchA), b = new Thread(branchB);
        a.start(); b.start(); a.join(); b.join();
        System.out.println("Registered patients : " + Patient.getRegisteredCount());
        System.out.println("Unique tokens issued: " + tokens.size() + " (no duplicates, synchronized static counter)");

        // Object life cycle
        Patient p1 = new Patient("Asha");                    // object created, p1 references it
        Patient p2 = p1;                                     // second reference to the same object
        WeakReference<Patient> watcher = new WeakReference<>(p1);
        p1 = null;                                           // one reference left -> still reachable
        System.gc();
        Thread.sleep(200);
        System.out.println("After p1 = null  : object still reachable? " + (watcher.get() != null));
        p2 = null;                                           // no references left -> eligible for garbage collection
        System.gc();
        Thread.sleep(200);
        System.out.println("After p2 = null  : object collected by GC? " + (watcher.get() == null)
                + " (System.gc() is only a request to the JVM)");
    }
}
