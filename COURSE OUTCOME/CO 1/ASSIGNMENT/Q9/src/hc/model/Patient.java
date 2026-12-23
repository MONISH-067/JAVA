package hc.model;

public class Patient {
    private final String id;                       // private: only this class can touch the state
    private String name;
    private int age;

    public Patient(String id, String name, int age) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Patient ID must not be blank");
        this.id = id;
        setName(name);
        setAge(age);
    }
    public String getId()   { return id; }
    public String getName() { return name; }
    public int getAge()     { return age; }

    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name must not be blank");
        this.name = name;
    }
    public void setAge(int age) {
        if (age < 0 || age > 120) throw new IllegalArgumentException("Age must be between 0 and 120");
        this.age = age;
    }
}
