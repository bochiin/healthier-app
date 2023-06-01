package com.oshiri.healthier.data.login;

import android.content.Context;
import android.view.View;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.google.android.material.snackbar.Snackbar;
import com.google.gson.Gson;
import com.oshiri.healthier.data.BaseDataSource;
import com.oshiri.healthier.data.ConnectionClient;
import com.oshiri.healthier.data.health.VolleyCallBack;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.UserVO;

import org.json.JSONException;
import org.json.JSONObject;

public class LoginDataSource extends BaseDataSource {

    public static final String URL_LOGIN_USER = BASE_URL + "login";

    public void login(VolleyCallBack callBack, Context context, final PatientVO patientVO, View view) throws JSONException {
        JSONObject jsonObject = toJson(patientVO);

        JsonObjectRequest sr = new JsonObjectRequest(Request.Method.POST, URL_LOGIN_USER, jsonObject,
                response -> {
                    try {
                        patientVO.setId(response.getLong("id"));
                        patientVO.setName(response.getString("name"));
                        patientVO.setSurname(response.getString("surname"));
                        patientVO.setPassword("");
                        patientVO.setToken(response.getString("token"));

                        Snackbar.make(view, "Login realizado com sucesso", Snackbar.LENGTH_SHORT).show();

                        callBack.onSuccess();
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                },
                error -> {
                    System.out.println(error.getMessage());
                    Snackbar.make(view, "Erro ao realizar login.", Snackbar.LENGTH_SHORT).show();
        });

        ConnectionClient.getInstance(context).addToRequestQueue(sr);
    }
}
