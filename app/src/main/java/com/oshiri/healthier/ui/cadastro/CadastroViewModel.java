package com.oshiri.healthier.ui.cadastro;

import android.content.Context;
import android.view.View;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.google.android.material.snackbar.Snackbar;
import com.oshiri.healthier.databinding.FragmentCadastroBinding;
import com.oshiri.healthier.domain.exceptions.ValidationException;
import com.oshiri.healthier.domain.useCases.RegisterUserUseCase;
import com.oshiri.healthier.domain.utils.TextInputLayoutUtils;
import com.oshiri.healthier.domain.vo.PatientVO;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class CadastroViewModel extends ViewModel {

    private final static DateTimeFormatter DATE_FORMATTER_BR = DateTimeFormatter.ofPattern("d/M/yyyy");
    private final MutableLiveData<String> mText;
    private final RegisterUserUseCase registerUserUseCase = new RegisterUserUseCase();

    public CadastroViewModel() {
        mText = new MutableLiveData<>();
        mText.setValue("Cadastro fragment");
    }

    public LiveData<String> getText() {
        return mText;
    }

    public View.OnClickListener registerNewUser(FragmentCadastroBinding binding, Context context) {
        return view -> {

            String name = TextInputLayoutUtils.getValue(binding.name);
            String surname = TextInputLayoutUtils.getValue(binding.surname);
            String email = TextInputLayoutUtils.getValue(binding.email);
            String password = TextInputLayoutUtils.getValue(binding.password);
            String confirmPassword = TextInputLayoutUtils.getValue(binding.confirmPassword);
            LocalDate dateOfBirth = LocalDate.parse(TextInputLayoutUtils.getValue(binding.dateOfBirthField), DATE_FORMATTER_BR);

            PatientVO patientVO = new PatientVO(name, surname, email, password, confirmPassword, dateOfBirth);

            try {
                registerUserUseCase.invoke(context, patientVO, view);

            } catch (ValidationException ve) {
                ve.printStackTrace();
                Snackbar.make(view, ve.getMessage(), Snackbar.LENGTH_SHORT).show();

            } catch (Exception e) {
                e.printStackTrace();

            }
        };
    }
}