package com.TATA_Strive.Hospital.Service;

import com.TATA_Strive.Hospital.Entity.Doctor;
import com.TATA_Strive.Hospital.Repository.Doctor_Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.print.Doc;
import java.util.List;

@Service
public class DoctorService {
    public List<Doctor> getAllDoctors(){
        return doctorRepository.findAll();
    }
    @Autowired
    private Doctor_Repository doctorRepository;

    public Doctor insertDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public Doctor updatedoctor(int doc_id,Doctor doctor) {
        Doctor doc1=doctorRepository.findById(doc_id).orElse(null);
        doc1.setDoctor_name(doctor.getDoctor_name());
        doc1.setSpeacialization(doctor.getSpeacialization());
        return doctorRepository.save(doc1);
    }

    public Doctor deleteDoctor(int doctor_id) {
        Doctor doctor2=doctorRepository.findById(doctor_id).orElse(null);
        if (doctor2 != null){
            doctorRepository.delete(doctor2);
        }
        return doctor2;
    }
}
