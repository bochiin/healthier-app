package com.oshiri.healthier.ui.login;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.lifecycle.ViewModel;

import com.google.android.material.snackbar.Snackbar;
import com.oshiri.healthier.data.health.VolleyCallBack;
import com.oshiri.healthier.databinding.FragmentLoginBinding;
import com.oshiri.healthier.domain.exceptions.ValidationException;
import com.oshiri.healthier.domain.useCases.LoginUseCase;
import com.oshiri.healthier.domain.utils.TextInputLayoutUtils;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.UserVO;
import com.oshiri.healthier.MainActivity;

import java.io.Serializable;

public class LoginViewModel extends ViewModel {

    private LoginUseCase loginUseCase = new LoginUseCase();

    public View.OnClickListener realizarLogin(FragmentLoginBinding binding, Context context) {
        return view -> {
            String email = TextInputLayoutUtils.getValue(binding.email);
            String password = TextInputLayoutUtils.getValue(binding.password);

            PatientVO userVO = new PatientVO(email, password);

            try {

                VolleyCallBack callBack = () -> {
                    Intent intent = new Intent(context, MainActivity.class);
                    Bundle b = new Bundle();
                    b.putSerializable(UserVO.ID_KEY, userVO);
                    intent.putExtras(b);

                    context.startActivity(intent);
                };

                loginUseCase.invoke(callBack, context, userVO, view);

            } catch (ValidationException ve) {
                Snackbar.make(view, ve.getMessage(), Snackbar.LENGTH_SHORT).show();
                ve.printStackTrace();

            } catch (Exception e) {
                e.printStackTrace();

            }
        };
    }
}
