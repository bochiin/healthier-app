package com.oshiri.healthier.domain.vo;

public class DoctorVO extends UserVO{

    public static final String ID_KEY = "DOCTOR";

    public DoctorVO(String name, String surname, String email, String password, String confirmPassword) {
        super(name, surname, email, password, confirmPassword);
    }

    public DoctorVO(String email, String password) {
        super(email, password);
    }
}
