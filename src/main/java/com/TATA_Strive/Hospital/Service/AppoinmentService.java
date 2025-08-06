package com.TATA_Strive.Hospital.Service;

import com.TATA_Strive.Hospital.Entity.Appoinments;
import com.TATA_Strive.Hospital.Repository.Appoinment_Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppoinmentService {
    @Autowired
    private Appoinment_Repository appoinmentRepository;

    public List<Appoinments> allAppoinments() {
        return appoinmentRepository.findAll();
    }

    public Appoinments addNewAppoinments(Appoinments appoinments) {
        return appoinmentRepository.save(appoinments);
    }


    public Appoinments updatePatients(int patientId, Appoinments appoinments) {
        Appoinments appoinments1=appoinmentRepository.findById(patientId).orElse(null);
        appoinments1.setAppoinment_id(appoinments.getAppoinment_id());
        appoinments1.setPatient_id(appoinments.getPatient_id());
        appoinments1.setDate(appoinments.getDate());
        return appoinmentRepository.save(appoinments1);
    }

    public Appoinments deleteAppoinments(int appoinmentId) {
    Appoinments appoinments2=appoinmentRepository.findById(appoinmentId).orElse(null);
    if (appoinments2 != null){
         appoinmentRepository.delete(appoinments2);
    }
    return appoinments2;
    }
}
