package com.oshiri.healthier.domain.vo.health;

import com.oshiri.healthier.domain.vo.PatientVO;

import java.io.Serializable;
import java.time.LocalDateTime;

public class WeightVO extends DataHealthVO implements Serializable {

    private Double kilograms;

    public WeightVO(Double kilograms, PatientVO patientVO, LocalDateTime date) {
        this.kilograms = kilograms;
        setDate(date);
        setPatientVO(patientVO);
    }
}
