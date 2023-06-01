package com.oshiri.healthier.data.health;

import android.content.Context;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.oshiri.healthier.data.BaseDataSource;
import com.oshiri.healthier.data.ConnectionClient;
import com.oshiri.healthier.domain.vo.ECGVO;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ECGDataSource extends BaseDataSource {

    public static final String URL_SAVE_RECORD = BASE_URL + "api/saveECGRecord";

    public void saveRecord(Context context, List<ECGVO> ecgRecords) throws JSONException {
        JSONArray jsonArray = toJson(ecgRecords);

        JsonArrayRequest sr = new JsonArrayRequest(Request.Method.POST, URL_SAVE_RECORD, jsonArray,
                response -> { },
                error -> System.out.print("Erro ao salvar registros ECG")){

            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = createBasicHeaderAuth(ecgRecords.get(0).getPatientVO());
                headers.put("Content-Type", "application/json");

                return headers;
            }
        };

        ConnectionClient.getInstance(context).addToRequestQueue(sr);
    }

}
