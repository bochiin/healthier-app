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
        if(!user.getPassword().equals(user.getConfirmPassword()))
            throw new ValidationException("As senhas não coincidem");

        if(user.getName() == null || user.getName().isBlank())
            throw new ValidationException("Nome não informado");

        if(user.getEmail() == null || user.getEmail().isBlank())
            throw new ValidationException("E-mail não informado");

        if(user.getSurname() == null || user.getSurname().isBlank())
            throw new ValidationException("Sobrenome não informado");

        cadastroDataSource.registerNewUser(context, user, view);
    }

}
