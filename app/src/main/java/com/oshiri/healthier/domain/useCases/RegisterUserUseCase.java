package com.oshiri.healthier.domain.useCases;

import android.content.Context;
import android.view.View;

import com.oshiri.healthier.data.cadastro.PatientDataSource;
import com.oshiri.healthier.domain.exceptions.ValidationException;
import com.oshiri.healthier.domain.vo.PatientVO;

import org.json.JSONException;

public class RegisterUserUseCase {

    private final PatientDataSource patientDataSource = new PatientDataSource();

    public void invoke(Context context, PatientVO patientVO, View view) throws ValidationException, JSONException {
        if(!patientVO.getPassword().equals(patientVO.getConfirmPassword()))
            throw new ValidationException("As senhas não coincidem");

        if(patientVO.getName() == null || patientVO.getName().isBlank())
            throw new ValidationException("Nome não informado");

        if(patientVO.getEmail() == null || patientVO.getEmail().isBlank())
            throw new ValidationException("E-mail não informado");

        if(patientVO.getSurname() == null || patientVO.getSurname().isBlank())
            throw new ValidationException("Sobrenome não informado");

        patientDataSource.registerNewPatient(context, patientVO, view);
    }

}
