package com.TATA_Strive.Hospital.Service;

import com.TATA_Strive.Hospital.Entity.Patient;
import com.TATA_Strive.Hospital.Repository.Patient_Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    @Autowired
    private Patient_Repository patientRepository;

    public List<Patient> allPatientList() {
        return patientRepository.findAll();
    }
    public Patient addPatient(Patient patient){
        return patientRepository.save(patient);
    }

    public Patient updatePatient(Patient patient,int patient_id) {
        Patient patient1=patientRepository.findById(patient_id).orElse(null);
        patient1.setPatient_name(patient.getPatient_name());
        patient1.setPatient_age(patient.getPatient_age());
        return patientRepository.save(patient1);
    }

    public Patient deletePatient(int patientid) {
        Patient patient2=patientRepository.findById(patientid).orElse(null);
        if (patient2 != null){
            patientRepository.delete(patient2);
        }
        return patient2;
    }
}
