package com.oshiri.healthier.domain.vo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalTime;

public class ECGVO implements Serializable {

    private UserVO user;
    private BigDecimal rate;
    private LocalTime time;

    public ECGVO(UserVO user, BigDecimal rate, LocalTime time) {
        this.user = user;
        this.rate = rate;
        this.time = time;
    }

    public UserVO getUser() {
        return user;
    }

    public void setUser(UserVO user) {
        this.user = user;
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
