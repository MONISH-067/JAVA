package hc.service;

import hc.model.*;
import java.math.BigDecimal;
import java.util.List;

public class SummaryService {
    public String dailySummary(List<Patient> patients, List<Appointment> appts, List<Bill> bills, int waiting) {
        BigDecimal billed = BigDecimal.ZERO, paid = BigDecimal.ZERO;
        for (Bill b : bills) {
            billed = billed.add(b.getAmount());
            if (b.getStatus() == Bill.Status.PAID) paid = paid.add(b.getAmount());
        }
        return "Patients registered : " + patients.size() + "\n"
             + "Appointments booked : " + appts.size() + "\n"
             + "Still waiting       : " + waiting + "\n"
             + "Total billed        : Rs " + billed + "\n"
             + "Total collected     : Rs " + paid;
    }
}
