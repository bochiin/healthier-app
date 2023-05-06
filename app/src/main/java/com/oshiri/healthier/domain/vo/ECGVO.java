package com.oshiri.healthier.domain.vo;

import java.io.Serializable;


public class ECGVO implements Serializable {

    private UserVO user;
    private double rate;
    private long time;

    public ECGVO(UserVO user, double rate, long time) {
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

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public long getTime() {
        return time;
    }

    public void setTime(long time) {
        this.time = time;
    }
}
