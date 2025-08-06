package com.TATA_Strive.Hospital.Controller;

import com.TATA_Strive.Hospital.Entity.Doctor;
import com.TATA_Strive.Hospital.Service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hospital/doctor")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;
    @GetMapping("/fetch")
    public ResponseEntity<List<Doctor>>  getAllDoctors(){
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }
    @PostMapping("")
    public  ResponseEntity<Doctor> insertDoctor(@RequestBody Doctor doctor){
        return  ResponseEntity.ok(doctorService.insertDoctor(doctor));
    }
    @PutMapping("{doc_id}")
    public ResponseEntity<Doctor> updatedoctor(@RequestBody Doctor doctor,@PathVariable int doc_id){
        return ResponseEntity.ok(doctorService.updatedoctor(doc_id,doctor));
    }
    @DeleteMapping("/{doctor_id}")
    public ResponseEntity<Doctor> deleteDoctor(@PathVariable int doctor_id ){
        return ResponseEntity.ok(doctorService.deleteDoctor(doctor_id));
    }
}
