package com.TATA_Strive.Hospital;

import com.TATA_Strive.Hospital.Entity.Appoinments;
import com.TATA_Strive.Hospital.Entity.Doctor;
import com.TATA_Strive.Hospital.Entity.Patient;
import com.TATA_Strive.Hospital.Repository.Appoinment_Repository;
import com.TATA_Strive.Hospital.Repository.Doctor_Repository;
import com.TATA_Strive.Hospital.Repository.Patient_Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HospitalApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(HospitalApplication.class, args);
	}
	@Autowired
	private Doctor_Repository doctorRepository;

	@Autowired
	private Patient_Repository patientRepository;

	@Autowired
	private Appoinment_Repository appoinmentRepository;

	@Override
	public void run(String... args) throws Exception {
		Doctor doctor=new Doctor();
		doctor.setDoctor_name("Dr Ali");
		doctor.setSpeacialization("Heart Speacialist");
		doctorRepository.save(doctor);

		Patient patient=new Patient();
		patient.setPatient_name("Irfan");
		patient.setPatient_age(18);
		patientRepository.save(patient);

		Appoinments appoinments=new Appoinments();
		appoinments.setDoctor_id(doctor);
		appoinments.setPatient_id(patient);
		appoinments.setDate("12/07/2025");
		appoinmentRepository.save(appoinments);
	}
}
