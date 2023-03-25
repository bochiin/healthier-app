package com.oshiri.healthier.ui.cadastro;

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
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.snackbar.Snackbar;
import com.oshiri.healthier.R;
import com.oshiri.healthier.databinding.ActivityCadastroBinding;
import com.oshiri.healthier.databinding.FragmentCadastroBinding;
import com.oshiri.healthier.domain.useCases.RegisterUserUseCase;
import com.oshiri.healthier.domain.exceptions.ValidationException;
import com.oshiri.healthier.domain.utils.TextInputLayoutUtils;
import com.oshiri.healthier.domain.vo.UserVO;
import com.oshiri.healthier.ui.login.LoginActivity;


public class CadastroActivity extends AppCompatActivity {

    private FragmentCadastroBinding binding;

    private static final String LOGIN_TEXT = "Já tem uma conta? Realizar Login.";

    private final CadastroViewModel cadastroViewModel = new CadastroViewModel();

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();

        binding = FragmentCadastroBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        SpannableString ss = new SpannableString(LOGIN_TEXT);
        ClickableSpan clickableSpan = new ClickableSpan() {
            @Override
            public void onClick(@NonNull View view) {
                startActivity(new Intent(getApplicationContext(), LoginActivity.class));
            }
        };
        ss.setSpan(clickableSpan, LOGIN_TEXT.indexOf("Realizar"), LOGIN_TEXT.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

        TextView textView = findViewById(R.id.login);
        textView.setText(ss);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(Color.TRANSPARENT);

        binding.btnSave.setOnClickListener(cadastroViewModel.registerNewUser(binding, this));
    }

}
