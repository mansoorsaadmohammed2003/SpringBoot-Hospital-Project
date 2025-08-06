package com.TATA_Strive.Hospital.Controller;

import com.TATA_Strive.Hospital.Entity.Appoinments;
import com.TATA_Strive.Hospital.Service.AppoinmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hospital/appoinment")
public class AppoinmentController {
    @Autowired
    private AppoinmentService appoinmentService;

    @GetMapping
    public ResponseEntity<List<Appoinments>> allAppoinments(){
        return ResponseEntity.ok(appoinmentService.allAppoinments());
    }

    @PostMapping
    private ResponseEntity<Appoinments> addNewAppoinments(@RequestBody Appoinments appoinments){
        return ResponseEntity.ok(appoinmentService.addNewAppoinments(appoinments));
    }

    @PutMapping("/{appoinment_id}")
    public ResponseEntity<Appoinments> updateAppoinments(@PathVariable int appoinment_id,@RequestBody Appoinments appoinments){
        return ResponseEntity.ok(appoinmentService.updatePatients(appoinment_id,appoinments));
    }

    @DeleteMapping("/{appoinment_id}")
    public ResponseEntity<Appoinments> deleteAppoinments(@PathVariable int appoinment_id){
        return ResponseEntity.ok(appoinmentService.deleteAppoinments(appoinment_id));
    }
}
