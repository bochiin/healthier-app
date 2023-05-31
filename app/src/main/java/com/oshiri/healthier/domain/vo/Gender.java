package com.oshiri.healthier.domain.vo;

public enum Gender {

    M ("Male"),
    F ("Female"),
    NINF("Not informed");

    private String name;

    Gender(String name) {
        this.name = name;
    }

}
