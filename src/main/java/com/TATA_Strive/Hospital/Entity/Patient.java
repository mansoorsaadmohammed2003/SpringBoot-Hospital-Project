package com.TATA_Strive.Hospital.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int patient_id;

    private String patient_name;
    private int patient_age;

    public int getPatient_id() {
        return patient_id;
    }

    public String getPatient_name() {
        return patient_name;
    }

    public int getPatient_age() {
        return patient_age;
    }

    public Patient(int patient_id, String patient_name, int patient_age) {
        this.patient_id = patient_id;
        this.patient_name = patient_name;
        this.patient_age = patient_age;
    }

    public void setPatient_id(int patient_id) {
        this.patient_id = patient_id;
    }

    public void setPatient_name(String patient_name) {
        this.patient_name = patient_name;
    }

    public void setPatient_age(int patient_age) {
        this.patient_age = patient_age;
    }
}
