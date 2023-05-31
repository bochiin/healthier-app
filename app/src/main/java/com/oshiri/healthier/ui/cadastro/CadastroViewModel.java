package com.oshiri.healthier.ui.cadastro;

import android.content.Context;
import android.view.View;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.google.android.material.snackbar.Snackbar;
import com.oshiri.healthier.databinding.ActivityCadastroBinding;
import com.oshiri.healthier.databinding.FragmentCadastroBinding;
import com.oshiri.healthier.domain.exceptions.ValidationException;
import com.oshiri.healthier.domain.useCases.RegisterUserUseCase;
import com.oshiri.healthier.domain.utils.TextInputLayoutUtils;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.UserVO;

import java.time.LocalDate;

public class CadastroViewModel extends ViewModel {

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

            PatientVO patientVO = new PatientVO(name, surname, email, password, confirmPassword);
            patientVO.setDateOfBirth(LocalDate.of(2000, 10, 10));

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