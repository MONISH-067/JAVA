package hc.service;

import hc.model.*;
import java.math.BigDecimal;
import java.util.List;

public class BillingService {
    private final List<FeePolicy> policies = List.of(new TeleFeePolicy(), new SubsidisedFeePolicy());

    public Bill generate(Appointment a) {
        BigDecimal fee = a.getDoctor().getFee();
        for (FeePolicy p : policies) fee = p.apply(fee, a);
        return new Bill(a, fee);
    }
}
