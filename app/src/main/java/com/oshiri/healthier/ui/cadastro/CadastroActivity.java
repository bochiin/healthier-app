package com.oshiri.healthier.ui.cadastro;

import android.app.DatePickerDialog;
import android.content.Context;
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

import com.google.android.material.textfield.TextInputLayout;
import com.oshiri.healthier.R;
import com.oshiri.healthier.databinding.FragmentCadastroBinding;
import com.oshiri.healthier.ui.login.LoginActivity;

import java.util.Calendar;


public class CadastroActivity extends AppCompatActivity {

    private FragmentCadastroBinding binding;

    private static final String LOGIN_TEXT = "Já tem uma conta? Realizar Login.";

    private final CadastroViewModel cadastroViewModel = new CadastroViewModel();

    EditText dateOfBirthField;
    DatePickerDialog datePickerDialog;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();

        binding = FragmentCadastroBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        dateOfBirthField = findViewById(R.id.dateOfBirthField);
        dateOfBirthField .setOnClickListener(this.createDatePicker(this, dateOfBirthField));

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

    public View.OnClickListener createDatePicker(Context context, EditText date){
        return v -> {
            final Calendar c = Calendar.getInstance();
            int mYear = c.get(Calendar.YEAR);
            int mMonth = c.get(Calendar.MONTH);
            int mDay = c.get(Calendar.DAY_OF_MONTH);

            datePickerDialog = new DatePickerDialog(context,
                    (view, year, monthOfYear, dayOfMonth) ->
                            date.setText(dayOfMonth + "/" + (monthOfYear + 1) + "/" + year), mYear, mMonth, mDay);
            datePickerDialog.show();
        };
    }

}
