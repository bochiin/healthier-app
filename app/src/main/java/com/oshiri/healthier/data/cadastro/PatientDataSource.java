package com.oshiri.healthier.data.cadastro;

import android.content.Context;
import android.view.View;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.google.android.material.snackbar.Snackbar;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.oshiri.healthier.data.BaseDataSource;
import com.oshiri.healthier.data.ConnectionClient;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.UserVO;

import org.json.JSONException;
import org.json.JSONObject;

import java.time.LocalDate;
import java.util.List;

public class PatientDataSource extends BaseDataSource {

    public static final String URL_REGISTER_NEW_USER = BASE_URL + "registerPatient";
    public static final String URL_CONSULT_USERS = BASE_URL + "api/users";

    public void registerNewPatient(Context context, final PatientVO patientVO, View view) throws JSONException {
        JSONObject jsonObject = toJson(patientVO);

        JsonObjectRequest sr = new JsonObjectRequest(Request.Method.POST, URL_REGISTER_NEW_USER, jsonObject,
                response -> {
                    Snackbar.make(view, "Cadastrado com sucesso.", Snackbar.LENGTH_SHORT).show();
                },
                error -> Snackbar.make(view, "Erro ao cadastrar usuário.", Snackbar.LENGTH_SHORT).show()
        );

        ConnectionClient.getInstance(context).addToRequestQueue(sr);
    }

    public List<UserVO> getUsers(Context context, View view) {
        return null;
    }

}
