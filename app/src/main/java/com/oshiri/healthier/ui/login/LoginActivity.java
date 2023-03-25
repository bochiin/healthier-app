package com.oshiri.healthier.ui.login;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.oshiri.healthier.R;
import com.oshiri.healthier.databinding.ActivityLoginBinding;
import com.oshiri.healthier.data.login.LoginDataSource;
import com.oshiri.healthier.databinding.FragmentLoginBinding;
import com.oshiri.healthier.ui.MainActivity;
import com.oshiri.healthier.ui.cadastro.CadastroActivity;
import com.oshiri.healthier.domain.utils.TextInputLayoutUtils;
import com.oshiri.healthier.domain.vo.UserVO;

public class LoginActivity extends AppCompatActivity {

    private static final String REGISTER_TEXT = "Ainda não tem uma conta? Cadastre-se.";

    private FragmentLoginBinding binding;

    private LoginViewModel loginViewModel = new LoginViewModel();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = FragmentLoginBinding.inflate(getLayoutInflater());

        getSupportActionBar().hide();
        setContentView(binding.getRoot());

        binding.btnLogin.setOnClickListener(loginViewModel.realizarLogin(binding, this));

        SpannableString ss = new SpannableString(REGISTER_TEXT);
        ClickableSpan clickableSpan = new ClickableSpan() {
            @Override
            public void onClick(@NonNull View view) {
                startActivity(new Intent(LoginActivity.this, CadastroActivity.class));
            }
        };
        ss.setSpan(clickableSpan, REGISTER_TEXT.indexOf("Cadastre-se"), REGISTER_TEXT.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

        TextView textView = findViewById(R.id.register);
        textView.setText(ss);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(Color.TRANSPARENT);
    }

}