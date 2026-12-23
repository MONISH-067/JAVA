package hc.model;

import java.math.BigDecimal;
import java.time.LocalTime;

public class Doctor {
    public static final int SLOT_COUNT = 8;          // 09:00 to 12:30, 30-minute slots

    private final String id;
    private final String name;
    private final String specialisation;
    private BigDecimal fee;
    private final Appointment[] schedule = new Appointment[SLOT_COUNT];

    public Doctor(String id, String name, String specialisation, BigDecimal fee) {
        if (id == null || id.isBlank())   throw new IllegalArgumentException("Doctor ID must not be blank");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Doctor name must not be blank");
        this.id = id; this.name = name; this.specialisation = specialisation;
        setFee(fee);
    }

    public void setFee(BigDecimal fee) {
        if (fee == null || fee.signum() < 0) throw new IllegalArgumentException("Fee must not be negative");
        this.fee = fee;
    }

    public String getId()             { return id; }
    public String getName()           { return name; }
    public String getSpecialisation() { return specialisation; }
    public BigDecimal getFee()        { return fee; }

    public boolean isSlotFree(int slot) { return schedule[slot] == null; }

    public void bookSlot(int slot, Appointment a) {
        if (slot < 0 || slot >= SLOT_COUNT) throw new IllegalArgumentException("Slot out of range: " + slot);
        if (schedule[slot] != null)         throw new IllegalStateException("Slot " + slot + " already booked for " + name);
        schedule[slot] = a;
    }

    public static LocalTime slotTime(int slot) { return LocalTime.of(9, 0).plusMinutes(30L * slot); }
}
