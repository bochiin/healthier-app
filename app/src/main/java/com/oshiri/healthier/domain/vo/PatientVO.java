package com.oshiri.healthier.domain.vo;

import com.oshiri.healthier.domain.vo.health.ECGVO;
import com.oshiri.healthier.domain.vo.health.SleepPeriodVO;
import com.oshiri.healthier.domain.vo.health.WeightVO;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

public class PatientVO extends UserVO implements Serializable {

    private LocalDate dateOfBirth;

    private double height;

    private Gender gender = Gender.NINF;

    private List<ECGVO> ecgData;

    private List<SleepPeriodVO> sleepPeriods;

    private List<WeightVO> weights;

    private String type = "patient";

    public PatientVO(String name, String surname, String email, String password, String confirmPassword, LocalDate dateOfBirth) {
        super(name, surname, email, password, confirmPassword);
        setDateOfBirth(dateOfBirth);
    }

    public PatientVO(String email, String password) {
        super(email, password);
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public List<ECGVO> getEcgData() {
        return ecgData;
    }

    public void setEcgData(List<ECGVO> ecgData) {
        this.ecgData = ecgData;
    }

    public List<SleepPeriodVO> getSleepPeriods() {
        return sleepPeriods;
    }

    public void setSleepPeriods(List<SleepPeriodVO> sleepPeriods) {
        this.sleepPeriods = sleepPeriods;
    }

    public List<WeightVO> getWeights() {
        return weights;
    }

    public void setWeights(List<WeightVO> weights) {
        this.weights = weights;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
