package hc.service;

import hc.model.Appointment;
import java.math.BigDecimal;
import java.math.RoundingMode;

/** Assumption: eligible patients pay 50% of the fee. */
public class SubsidisedFeePolicy implements FeePolicy {
    @Override public BigDecimal apply(BigDecimal fee, Appointment a) {
        if (!a.getPatient().isSubsidyEligible()) return fee;
        return fee.multiply(new BigDecimal("0.50")).setScale(2, RoundingMode.HALF_UP);
    }
}
