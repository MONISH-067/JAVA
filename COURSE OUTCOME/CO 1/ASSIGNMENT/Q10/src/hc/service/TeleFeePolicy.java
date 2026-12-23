package hc.service;

import hc.model.*;
import java.math.BigDecimal;
import java.math.RoundingMode;

/** Assumption: tele-consultation costs 75% of the in-person fee. */
public class TeleFeePolicy implements FeePolicy {
    @Override public BigDecimal apply(BigDecimal fee, Appointment a) {
        if (a.getMode() != ConsultationMode.TELE) return fee;
        return fee.multiply(new BigDecimal("0.75")).setScale(2, RoundingMode.HALF_UP);
    }
}
