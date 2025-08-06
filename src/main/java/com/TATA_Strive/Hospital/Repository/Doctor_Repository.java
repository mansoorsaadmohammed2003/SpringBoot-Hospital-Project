package com.TATA_Strive.Hospital.Repository;

import com.TATA_Strive.Hospital.Entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Doctor_Repository extends JpaRepository<Doctor,Integer> {
}
