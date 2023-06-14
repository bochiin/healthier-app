package com.oshiri.healthier.domain.useCases;

import android.content.Context;
import android.view.View;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.oshiri.healthier.data.cadastro.PatientDataSource;
import com.oshiri.healthier.domain.exceptions.ValidationException;
import com.oshiri.healthier.domain.vo.PatientVO;

import org.json.JSONException;

public class UpdatePasswordUseCase {

    final PatientDataSource patientDataSource = new PatientDataSource();

    public void invoke(Context context, View view, PatientVO patientVO, String oldPassword,
                       String confirmPassword, String newPassword) throws JSONException, ValidationException {

        if(!newPassword.equals(confirmPassword))
            throw new ValidationException("As senhas não coincidem");

        patientDataSource.updatePassword(context, view, patientVO, oldPassword, newPassword);
    }

}
