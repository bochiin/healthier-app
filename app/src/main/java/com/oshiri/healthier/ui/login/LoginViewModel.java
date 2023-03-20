package com.oshiri.healthier.ui.login;

import android.content.Context;
import android.view.View;

import androidx.lifecycle.ViewModel;

import com.oshiri.healthier.data.login.LoginDataSource;
import com.oshiri.healthier.databinding.ActivityLoginBinding;
import com.oshiri.healthier.domain.utils.TextInputLayoutUtils;
import com.oshiri.healthier.domain.vo.UserVO;

public class LoginViewModel extends ViewModel {

    private LoginDataSource loginDataSource = new LoginDataSource();

    public View.OnClickListener realizarLogin(ActivityLoginBinding binding, Context context) {
        return view -> {
            String email = TextInputLayoutUtils.getValue(binding.email);
            String password = TextInputLayoutUtils.getValue(binding.password);

            UserVO userVO = new UserVO(email, password);

            try {
                loginDataSource.login(context, userVO, view);

            } catch (Exception e) {
                e.printStackTrace();

            }
        };
    }
}
