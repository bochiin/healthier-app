package com.oshiri.healthier.domain.vo.health;

import java.io.Serializable;
import java.time.LocalDateTime;

public class SleepPeriodVO extends DataHealthVO implements Serializable {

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
