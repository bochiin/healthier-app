package com.oshiri.healthier.data.health;

import android.content.Context;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.google.gson.Gson;
import com.oshiri.healthier.data.BaseDataSource;
import com.oshiri.healthier.data.ConnectionClient;
import com.oshiri.healthier.domain.vo.ECGVO;
import com.oshiri.healthier.domain.vo.UserVO;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class ECGDataSource extends BaseDataSource {

    public static final String URL_SAVE_RECORD = BASE_URL + "api/saveECGRecord";

    public void saveRecord(Context context, ECGVO ecgRecord) throws JSONException {
        JSONObject jsonObject = new JSONObject(new Gson().toJson(ecgRecord));

        JsonObjectRequest sr = new JsonObjectRequest(Request.Method.POST, URL_SAVE_RECORD, jsonObject,
                response -> { },
                error -> System.out.print("Erro ao salvar registros ECG")){

            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = createBasicHeaderAuth(ecgRecord.getUser());
                headers.put("Content-Type", "application/json");

                return headers;
            }
        };

        ConnectionClient.getInstance(context).addToRequestQueue(sr);
    }

}
