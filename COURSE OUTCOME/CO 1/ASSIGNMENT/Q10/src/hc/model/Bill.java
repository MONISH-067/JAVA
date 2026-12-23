package hc.model;

import java.math.BigDecimal;

public class Bill {
    public enum Status { PENDING, PAID }

    private final Appointment appointment;
    private final BigDecimal amount;
    private Status status = Status.PENDING;

    public Bill(Appointment appointment, BigDecimal amount) {
        if (appointment == null || amount == null || amount.signum() < 0)
            throw new IllegalArgumentException("Invalid bill");
        this.appointment = appointment; this.amount = amount;
    }

    public Appointment getAppointment() { return appointment; }
    public BigDecimal getAmount()       { return amount; }
    public Status getStatus()           { return status; }
    public void pay()                   { status = Status.PAID; }
}
