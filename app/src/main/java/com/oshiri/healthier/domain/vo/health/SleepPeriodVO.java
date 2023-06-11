package com.oshiri.healthier.domain.vo.health;

import com.oshiri.healthier.domain.vo.PatientVO;

import java.io.Serializable;
import java.time.LocalDateTime;

public class SleepPeriodVO extends DataHealthVO implements Serializable {

    private LocalDateTime dateStart;

    private LocalDateTime dateEnd;

    public SleepPeriodVO(LocalDateTime dateStart, LocalDateTime dateEnd, LocalDateTime date, PatientVO patientVO) {
        this.dateStart = dateStart;
        this.dateEnd = dateEnd;
        setDate(date);
        setPatientVO(patientVO);
    }

    public LocalDateTime getDateStart() {
        return dateStart;
    }

    public void setDateStart(LocalDateTime dateStart) {
        this.dateStart = dateStart;
    }

    public LocalDateTime getDateEnd() {
        return dateEnd;
    }

    public void setDateEnd(LocalDateTime dateEnd) {
        this.dateEnd = dateEnd;
    }
}
