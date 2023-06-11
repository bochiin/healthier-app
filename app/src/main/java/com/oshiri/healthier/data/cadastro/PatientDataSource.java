package com.oshiri.healthier.data.cadastro;

import android.content.Context;
import android.view.View;


import com.android.volley.Request;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.HttpResponse;
import com.android.volley.toolbox.JsonObjectRequest;
import com.google.android.material.snackbar.Snackbar;
import com.oshiri.healthier.data.BaseDataSource;
import com.oshiri.healthier.data.ConnectionClient;
import com.oshiri.healthier.domain.vo.PatientVO;

import org.json.JSONException;
import org.json.JSONObject;

import java.nio.charset.StandardCharsets;

public class PatientDataSource extends BaseDataSource {

    public static final String URL_REGISTER_NEW_USER = BASE_URL + "registerPatient";

    public void registerNewPatient(Context context, final PatientVO patientVO, View view) throws JSONException {
        JSONObject jsonObject = toJson(patientVO);

        JsonObjectRequest sr = new JsonObjectRequest(Request.Method.POST, URL_REGISTER_NEW_USER, jsonObject,
                response -> Snackbar.make(view, "Cadastrado com sucesso.", Snackbar.LENGTH_SHORT).show(),
                error -> Snackbar.make(view, getErrorRequestMessage(error, "Erro ao cadastrar usuário."), Snackbar.LENGTH_SHORT).show()
        );

        ConnectionClient.getInstance(context).addToRequestQueue(sr);
    }

}
