package com.TATA_Strive.Hospital.Repository;

import com.TATA_Strive.Hospital.Entity.Appoinments;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Appoinment_Repository extends JpaRepository<Appoinments,Integer> {

}
