package hc.service;

import hc.model.Patient;
import java.util.ArrayList;
import java.util.List;

public class RegistrationService {
    private final List<Patient> patients = new ArrayList<>();

    public Patient register(Patient p) {
        if (patients.contains(p)) throw new IllegalStateException("Patient " + p.getId() + " already registered");
        p.assignToken(TokenService.nextToken());
        patients.add(p);
        return p;
    }
    public List<Patient> all() { return patients; }
}
