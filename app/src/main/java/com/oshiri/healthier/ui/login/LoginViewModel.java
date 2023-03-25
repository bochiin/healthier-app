package com.oshiri.healthier.ui.login;

import android.content.Context;
import android.content.Intent;
import android.view.View;

import androidx.lifecycle.ViewModel;

import com.google.android.material.snackbar.Snackbar;
import com.oshiri.healthier.data.login.LoginDataSource;
import com.oshiri.healthier.databinding.ActivityLoginBinding;
import com.oshiri.healthier.databinding.FragmentLoginBinding;
import com.oshiri.healthier.domain.exceptions.ValidationException;
import com.oshiri.healthier.domain.useCases.LoginUseCase;
import com.oshiri.healthier.domain.utils.TextInputLayoutUtils;
import com.oshiri.healthier.domain.vo.UserVO;
import com.oshiri.healthier.ui.MainActivity;

public class LoginViewModel extends ViewModel {

    private LoginUseCase loginUseCase = new LoginUseCase();

    public View.OnClickListener realizarLogin(FragmentLoginBinding binding, Context context) {
        return view -> {
            String email = TextInputLayoutUtils.getValue(binding.email);
            String password = TextInputLayoutUtils.getValue(binding.password);

            UserVO userVO = new UserVO(email, password);

            try {
                loginUseCase.invoke(context, userVO, view);
                context.startActivity(new Intent(context, MainActivity.class));

            } catch (ValidationException ve) {
                Snackbar.make(view, ve.getMessage(), Snackbar.LENGTH_SHORT).show();
                ve.printStackTrace();

            } catch (Exception e) {
                e.printStackTrace();

            }
        };
    }
}
