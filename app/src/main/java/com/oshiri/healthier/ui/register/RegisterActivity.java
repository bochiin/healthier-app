package com.oshiri.healthier.ui.register;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.oshiri.healthier.R;
import com.oshiri.healthier.databinding.FragmentRegisterBinding;
import com.oshiri.healthier.ui.UtilsViewModel;
import com.oshiri.healthier.ui.login.LoginActivity;

public class RegisterActivity extends AppCompatActivity {

    private FragmentRegisterBinding binding;

    private static final String LOGIN_TEXT = "Já tem uma conta? Realizar Login.";

    private final RegisterViewModel registerViewModel = new RegisterViewModel();

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();

        binding = FragmentRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        EditText dateOfBirthField = findViewById(R.id.dateOfBirthField);
        dateOfBirthField.setOnClickListener(UtilsViewModel.openDatePicker(dateOfBirthField, "Insira sua data de nascimento", this));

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

        binding.btnSave.setOnClickListener(registerViewModel.registerNewUser(binding, this));
    }

}
