package com.TATA_Strive.Hospital.Entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int doctor_id;

    private String doctor_name;
    private String speacialization;

    public int getDoctor_id() {
        return doctor_id;
    }

    public void setDoctor_id(int doctor_id) {
        this.doctor_id = doctor_id;
    }

    public void setSpeacialization(String speacialization) {
        this.speacialization = speacialization;
    }

    public void setDoctor_name(String doctor_name) {
        this.doctor_name = doctor_name;
    }

    public String getDoctor_name() {
        return doctor_name;
    }

    public Doctor(int doctor_id, String speacialization, String doctor_name) {
        this.doctor_id = doctor_id;
        this.speacialization = speacialization;
        this.doctor_name = doctor_name;
    }

    public String getSpeacialization() {
        return speacialization;
    }
}
