package com.TATA_Strive.Hospital.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Appoinments {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int appoinment_id;
    @ManyToOne
    private Doctor doctor_id;//foreign key from Doctor class
    @ManyToOne
    private Patient patient_id;//foreign key from Patient class
    private String date;

    public Appoinments(int appoinment_id, Doctor doctor_id, Patient patient_id, String date) {
        this.appoinment_id = appoinment_id;
        this.doctor_id = doctor_id;
        this.patient_id = patient_id;
        this.date = date;
    }

    public void setAppoinment_id(int appoinment_id) {
        this.appoinment_id = appoinment_id;
    }

    public void setDoctor_id(Doctor doctor_id) {
        this.doctor_id = doctor_id;
    }

    public void setPatient_id(Patient patient_id) {
        this.patient_id = patient_id;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public int getAppoinment_id() {
        return appoinment_id;
    }

    public Doctor getDoctor_id() {
        return doctor_id;
    }

    public Patient getPatient_id() {
        return patient_id;
    }

    public String getDate() {
        return date;
    }
}
