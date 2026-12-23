package hc.model;

/** Base class for every patient. State is private and validated in the constructor. */
public abstract class Patient {
    private static int registeredCount = 0;          // class-level information (Q5)

    private final String id;
    private final String name;
    private final int age;
    private int token;                               // 0 = not yet allocated
    private boolean subsidyEligible = false;         // added for the subsidised-fee requirement

    protected Patient(String id, String name, int age) {
        if (id == null || id.isBlank())     throw new IllegalArgumentException("Patient ID must not be blank");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Patient name must not be blank");
        if (age < 0 || age > 120)           throw new IllegalArgumentException("Age must be between 0 and 120");
        this.id = id.trim();
        this.name = name.trim();
        this.age = age;
        registeredCount++;
    }

    public final String getId()   { return id; }
    public String getName()       { return name; }
    public int getAge()           { return age; }
    public int getToken()         { return token; }
    public boolean isSenior()     { return age >= 60; }
    public boolean isSubsidyEligible()           { return subsidyEligible; }
    public void setSubsidyEligible(boolean flag) { subsidyEligible = flag; }

    public void assignToken(int t) {
        if (token != 0) throw new IllegalStateException("Token already assigned");
        token = t;
    }

    public abstract int calculatePriority();
    public abstract String getCategory();

    public static int getRegisteredCount() { return registeredCount; }

    @Override public boolean equals(Object o) {
        return o instanceof Patient p && id.equals(p.id);
    }
    @Override public int hashCode() { return id.hashCode(); }
    @Override public String toString() { return getCategory() + "[" + id + ", " + name + ", token " + token + "]"; }
}
