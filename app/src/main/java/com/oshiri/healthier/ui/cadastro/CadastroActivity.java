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
import com.google.gson.Gson;
import com.oshiri.healthier.R;
import com.oshiri.healthier.databinding.ActivityCadastroBinding;
import com.oshiri.healthier.ui.login.LoginActivity;
import com.oshiri.healthier.utils.TextInputLayoutUtils;
import com.oshiri.healthier.vo.UserVO;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class CadastroActivity extends AppCompatActivity {

    private ActivityCadastroBinding binding;

    private static final String LOGIN_TEXT = "Já tem uma conta? Realizar Login.";

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();
        setContentView(R.layout.activity_cadastro);

        binding = ActivityCadastroBinding.inflate(getLayoutInflater());

        SpannableString ss = new SpannableString(LOGIN_TEXT);
        ClickableSpan clickableSpan = new ClickableSpan() {
            @Override
            public void onClick(@NonNull View view) {
                // TODO aqui precisa ser a Activity de Login
                startActivity(new Intent(CadastroActivity.this, LoginActivity.class));
            }
        };
        ss.setSpan(clickableSpan, LOGIN_TEXT.indexOf("Realizar"), LOGIN_TEXT.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

        TextView textView = findViewById(R.id.login);
        textView.setText(ss);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(Color.TRANSPARENT);

        Button button = findViewById(R.id.btnSave);
        button.setOnClickListener(saveUser);
    }



    View.OnClickListener saveUser = view -> {
        String name = TextInputLayoutUtils.getValue(binding.name);
        String surname = TextInputLayoutUtils.getValue(binding.surname);
        String email = TextInputLayoutUtils.getValue(binding.email);
        String password = TextInputLayoutUtils.getValue(binding.password);
        String confirmPassword = TextInputLayoutUtils.getValue(binding.confirmPassword);

        if(!password.equals(confirmPassword)) {
            Snackbar.make(view, "As senhas não coincidem", Snackbar.LENGTH_SHORT)
                    .show();
            return;
        }

        OkHttpClient okHttpClient = new OkHttpClient();

        UserVO userVO = new UserVO(name, surname, email, password);

        RequestBody body = RequestBody.create(new Gson().toJson(userVO), MediaType.get("application/json; charset=utf-8"));

        Request request = new Request.Builder()
                .url("http://10.0.2.2:8080/user")
                .post(body)
                .build();

        okHttpClient.newCall(request)
                .enqueue(new Callback() {
                    @Override
                    public void onFailure(@NonNull Call call, @NonNull IOException e) {
                        System.err.println(e.getMessage());
                        e.printStackTrace();
                        Snackbar.make(view, "Erro ao cadastrar usuário.", Snackbar.LENGTH_SHORT)
                                .show();
                    }

                    @Override
                    public void onResponse(@NonNull Call call, @NonNull Response response) {
                        boolean successful = response.isSuccessful();
                        if(successful)
                            Snackbar.make(view, "Cadastrado com sucesso.", Snackbar.LENGTH_SHORT)
                                    .show();
                    }
                });
    };



}
