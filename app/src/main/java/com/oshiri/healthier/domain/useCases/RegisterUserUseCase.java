package com.oshiri.healthier.domain.useCases;

import android.content.Context;
import android.view.View;

import com.oshiri.healthier.data.cadastro.CadastroDataSource;
import com.oshiri.healthier.domain.exceptions.ValidationException;
import com.oshiri.healthier.domain.vo.UserVO;

import org.json.JSONException;

public class RegisterUserUseCase {

    private final CadastroDataSource cadastroDataSource = new CadastroDataSource();

    public void invoke(Context context, UserVO user, View view) throws ValidationException, JSONException {
        if(!user.getPassword().equals(user.getConfirmPassword())) {
            throw new ValidationException("As senhas não coincidem");
        }

        cadastroDataSource.registerNewUser(context, user, view);
    }

}
