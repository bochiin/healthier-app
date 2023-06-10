package com.oshiri.healthier.data.health;

import android.content.Context;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.oshiri.healthier.data.BaseDataSource;
import com.oshiri.healthier.data.ConnectionClient;
import com.oshiri.healthier.domain.vo.health.SleepPeriodVO;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class SleepPeriodDataSource extends BaseDataSource {

    private static final String URL_SAVE_RECORD = BASE_URL + "api/saveSleepPeriod";

    public void saveRecord(Context context, SleepPeriodVO sleepPeriodVO) throws JSONException {
        JSONObject jsonObject = toJson(sleepPeriodVO);

        JsonObjectRequest sr = new JsonObjectRequest(Request.Method.POST, URL_SAVE_RECORD, jsonObject,
                response -> { },
                error -> System.out.print("Erro ao salvar período de sono")) {

            @Override
            public Map<String, String> getHeaders() {
                HashMap<String, String> headers = createBasicHeaderAuth(sleepPeriodVO.getPatientVO());
                headers.put("Content-Type", "application/json");

                return headers;
            }
        };

        ConnectionClient.getInstance(context).addToRequestQueue(sr);
    }

}
