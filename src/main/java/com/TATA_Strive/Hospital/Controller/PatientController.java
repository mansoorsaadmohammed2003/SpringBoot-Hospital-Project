package com.TATA_Strive.Hospital.Controller;

import com.TATA_Strive.Hospital.Entity.Patient;
import com.TATA_Strive.Hospital.Service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hospital/patient")
public class PatientController {
    @Autowired
    private PatientService patientService;

    @GetMapping
    public ResponseEntity<List<Patient>> allPateintList(){
        return ResponseEntity.ok(patientService.allPatientList());
    }

    @PostMapping
    public ResponseEntity<Patient> addPatient(@RequestBody Patient patient){
        return ResponseEntity.ok(patientService.addPatient(patient));
    }
    @PutMapping("/{patient_id}")
    public ResponseEntity<Patient> updatePatient(@PathVariable int patient_id,@RequestBody Patient patient){
        return ResponseEntity.ok(patientService.updatePatient(patient,patient_id));
    }
    @DeleteMapping("/{patient_id}")
    public ResponseEntity<Patient> deletePatient(@PathVariable int patient_id){
        return ResponseEntity.ok(patientService.deletePatient(patient_id));
    }
}
