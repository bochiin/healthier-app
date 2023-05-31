package com.oshiri.healthier.domain.useCases;

import android.content.Context;
import android.view.View;

import com.oshiri.healthier.data.health.VolleyCallBack;
import com.oshiri.healthier.data.login.LoginDataSource;
import com.oshiri.healthier.domain.exceptions.ValidationException;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.UserVO;

import org.json.JSONException;

public class LoginUseCase {

    private LoginDataSource loginDataSource = new LoginDataSource();

    public void invoke(VolleyCallBack callBack, Context context, PatientVO patientVO, View view) throws JSONException, ValidationException {
        if(patientVO.getPassword() == null || patientVO.getPassword().isBlank())
            throw new ValidationException("Senha não informada");

        if(patientVO.getEmail() == null || patientVO.getEmail().isBlank())
            throw new ValidationException("E-mail não informado");

        loginDataSource.login(callBack, context, patientVO, view);
    }
}
