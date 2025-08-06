package com.TATA_Strive.Hospital.Repository;

import com.TATA_Strive.Hospital.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Patient_Repository extends JpaRepository<Patient,Integer> {
}
