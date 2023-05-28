package com.oshiri.healthier.domain.vo;

import java.time.LocalDateTime;

public class SleepPeriodVO {

    private LocalDateTime dateStart;

    private LocalDateTime dateEnd;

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
