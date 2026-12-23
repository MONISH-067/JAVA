package hc.model;

import java.math.BigDecimal;

public class Doctor {
    private final String id;
    private BigDecimal fee;
    private final boolean[] booked = new boolean[8];

    public Doctor(String id, BigDecimal fee) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Doctor ID must not be blank");
        this.id = id;
        setFee(fee);
    }
    public String getId() { return id; }
    public BigDecimal getFee() { return fee; }
    public void setFee(BigDecimal fee) {
        if (fee == null || fee.signum() < 0) throw new IllegalArgumentException("Fee must not be negative");
        this.fee = fee;
    }
    boolean isFree(int slot) { return !booked[slot]; }          // package-private: used by service layer only through book()
    public void book(int slot) {
        if (slot < 0 || slot >= booked.length) throw new IllegalArgumentException("Slot out of range");
        if (booked[slot]) throw new IllegalStateException("Slot " + slot + " is already booked");
        booked[slot] = true;
    }
}
