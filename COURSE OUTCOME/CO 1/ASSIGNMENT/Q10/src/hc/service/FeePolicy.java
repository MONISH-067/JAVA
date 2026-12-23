package hc.service;

import hc.model.Appointment;
import java.math.BigDecimal;

/** One pricing rule. A new fee rule is a new class implementing this interface. */
public interface FeePolicy {
    BigDecimal apply(BigDecimal fee, Appointment appointment);
}
