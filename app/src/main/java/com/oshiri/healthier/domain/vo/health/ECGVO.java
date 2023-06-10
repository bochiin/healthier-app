package com.oshiri.healthier.domain.vo.health;

import com.oshiri.healthier.domain.vo.PatientVO;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class ECGVO extends DataHealthVO implements Serializable {

    private BigDecimal rate;
    private LocalTime time;

    public ECGVO(PatientVO patientVO, BigDecimal rate, LocalTime time, LocalDateTime date) {
        this.rate = rate;
        this.time = time;
        setPatientVO(patientVO);
        setDate(date);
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
