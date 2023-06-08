package com.oshiri.healthier.domain.vo;

import com.google.gson.annotations.SerializedName;

import java.time.LocalDateTime;

public abstract class DataHealthVO {

    @SerializedName("patient")
    private PatientVO patientVO;

    private LocalDateTime date;

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public PatientVO getPatientVO() {
        return patientVO;
    }

    public void setPatientVO(PatientVO patientVO) {
        this.patientVO = patientVO;
    }

}
