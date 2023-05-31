package com.oshiri.healthier.domain.vo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalTime;

public class ECGVO implements Serializable {

    private PatientVO patientVO;
    private BigDecimal rate;
    private LocalTime time;

    public ECGVO(PatientVO patientVO, BigDecimal rate, LocalTime time) {
        this.patientVO = patientVO;
        this.rate = rate;
        this.time = time;
    }

    public PatientVO getPatientVO() {
        return patientVO;
    }

    public void setPatientVO(PatientVO patientVO) {
        this.patientVO = patientVO;
    }

    public BigDecimal getRate() {
        return rate;
    }

    public void setRate(BigDecimal rate) {
        this.rate = rate;
    }

    public LocalTime getTime() {
        return time;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }
}
