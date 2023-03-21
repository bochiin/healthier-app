package com.oshiri.healthier.data.login;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.View;

import androidx.security.crypto.EncryptedSharedPreferences;
import androidx.security.crypto.MasterKey;
import androidx.security.crypto.MasterKeys;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.google.android.material.snackbar.Snackbar;
import com.google.gson.Gson;
import com.oshiri.healthier.data.BaseDataSource;
import com.oshiri.healthier.data.ConnectionClient;
import com.oshiri.healthier.domain.utils.LoginUtils;
import com.oshiri.healthier.domain.vo.UserVO;
import com.oshiri.healthier.ui.MainActivity;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.security.GeneralSecurityException;

public class LoginDataSource extends BaseDataSource {

    public static final String URL_LOGIN_USER = BASE_URL + "login";



    public void login(Context context, final UserVO user, View view) throws JSONException {
        JSONObject jsonObject = new JSONObject(new Gson().toJson(user));

        JsonObjectRequest sr = new JsonObjectRequest(Request.Method.POST, URL_LOGIN_USER, jsonObject,
                response -> {
                    Snackbar.make(view, "Login realizado com sucesso", Snackbar.LENGTH_SHORT).show();

                    UserVO userConsult = new Gson().fromJson(response.toString(), UserVO.class);

                    LoginUtils.setSharedPreferences(context, userConsult);

                    Intent intent = new Intent(context, MainActivity.class);

                    context.startActivity(intent);
                },
                error -> Snackbar.make(view, "Erro ao realizar login.", Snackbar.LENGTH_SHORT).show());

        ConnectionClient.getInstance(context).addToRequestQueue(sr);
    }

}
