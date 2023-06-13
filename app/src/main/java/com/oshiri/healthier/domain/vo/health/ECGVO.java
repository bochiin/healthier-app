package com.oshiri.healthier.domain.vo.health;

import com.oshiri.healthier.domain.vo.PatientVO;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class ECGVO extends DataHealthVO implements Serializable {

    private BigDecimal rate;
    private long time;

    public ECGVO(PatientVO patientVO, BigDecimal rate, long time, LocalDateTime date) {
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

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }
}
