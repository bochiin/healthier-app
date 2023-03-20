package com.oshiri.healthier.data.cadastro;

import android.content.Context;
import android.view.View;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.google.android.material.snackbar.Snackbar;
import com.google.gson.Gson;
import com.oshiri.healthier.data.BaseDataSource;
import com.oshiri.healthier.data.ConnectionClient;
import com.oshiri.healthier.domain.vo.UserVO;

import org.json.JSONException;
import org.json.JSONObject;

public class CadastroDataSource extends BaseDataSource {

    public static final String URL_REGISTER_NEW_USER = BASE_URL + "register";

    public void registerNewUser(Context context, final UserVO user, View view) throws JSONException {
        JSONObject jsonObject = new JSONObject(new Gson().toJson(user));

        JsonObjectRequest sr = new JsonObjectRequest(Request.Method.POST, URL_REGISTER_NEW_USER, jsonObject,
                response -> {
                    Snackbar.make(view, "Cadastrado com sucesso.", Snackbar.LENGTH_SHORT).show();
                    // TODO redirecionar para tela de login
                },
                error -> Snackbar.make(view, "Erro ao cadastrar usuário.", Snackbar.LENGTH_SHORT).show()
        );

        ConnectionClient.getInstance(context).addToRequestQueue(sr);
    }

}
