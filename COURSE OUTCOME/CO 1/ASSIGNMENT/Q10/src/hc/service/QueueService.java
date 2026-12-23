package hc.service;

import hc.model.*;
import java.util.ArrayList;
import java.util.List;

public class QueueService {
    private final List<Patient> waiting = new ArrayList<>();     // kept in token order

    public void add(Patient p) { waiting.add(p); }
    public int size()          { return waiting.size(); }

    /** Highest priority first; equal priority -> lower token first. Returns null when the queue is empty. */
    public Patient next() {
        if (waiting.isEmpty()) return null;
        Patient best = null;
        for (Patient p : waiting) {
            if (best == null || p.calculatePriority() > best.calculatePriority()) best = p;
            if (best.calculatePriority() == EmergencyPatient.MAX_PRIORITY) break;   // first emergency = lowest token
        }
        waiting.remove(best);
        return best;
    }
}
