package com.oshiri.healthier.domain.useCases;

import android.content.Context;
import android.view.View;

import com.oshiri.healthier.data.health.VolleyCallBack;
import com.oshiri.healthier.data.login.LoginDataSource;
import com.oshiri.healthier.domain.exceptions.ValidationException;
import com.oshiri.healthier.domain.vo.UserVO;

import org.json.JSONException;

public class LoginUseCase {

    private LoginDataSource loginDataSource = new LoginDataSource();

    public void invoke(VolleyCallBack callBack, Context context, UserVO userVO, View view) throws JSONException, ValidationException {
        if(userVO.getPassword() == null || userVO.getPassword().isBlank())
            throw new ValidationException("Senha não informada");

        if(userVO.getEmail() == null || userVO.getEmail().isBlank())
            throw new ValidationException("E-mail não informado");

        loginDataSource.login(callBack, context, userVO, view);
    }
}
