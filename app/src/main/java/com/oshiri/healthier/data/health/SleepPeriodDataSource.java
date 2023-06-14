package com.oshiri.healthier.data.health;

import android.content.Context;
import android.view.View;

import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.google.android.material.snackbar.Snackbar;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.oshiri.healthier.data.BaseDataSource;
import com.oshiri.healthier.data.ConnectionClient;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.health.SleepPeriodVO;

import org.json.JSONException;
import org.json.JSONObject;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SleepPeriodDataSource extends BaseDataSource {

    private static final String URL_SAVE_RECORD = BASE_URL + "api/saveSleepPeriod";

    private static final String URL_GET_SLEEP_PERIOD = BASE_URL + "api/getSleepPeriodRecords/";

    public void saveRecord(Context context, View view, SleepPeriodVO sleepPeriodVO) throws JSONException {
        JSONObject jsonObject = toJson(sleepPeriodVO);

        JsonObjectRequest sr = new JsonObjectRequest(Request.Method.POST, URL_SAVE_RECORD, jsonObject,
                response -> Snackbar.make(view, "Período de sono salvo com sucesso!", Snackbar.LENGTH_SHORT).show(),
                error -> Snackbar.make(view, "Erro ao salvar período de sono", Snackbar.LENGTH_SHORT).show()) {

            @Override
            public Map<String, String> getHeaders() {
                HashMap<String, String> headers = createBasicHeaderAuth(sleepPeriodVO.getPatientVO());
                headers.put("Content-Type", "application/json");

                return headers;
            }
        };

        ConnectionClient.getInstance(context).addToRequestQueue(sr);
    }

    public void getSleepPeriod(Context context, View view, PatientVO userVO, SleepPeriodCallback callback) {
        StringRequest stringRequest = new StringRequest(Request.Method.GET, URL_GET_SLEEP_PERIOD + userVO.getId(),
                response -> {
                    List<SleepPeriodVO> periods = new ArrayList<>();

                    JsonElement jsonElement = JsonParser.parseString(response);

                    for (JsonElement element : jsonElement.getAsJsonArray()) {
                        JsonObject jsonObject = element.getAsJsonObject();

                        String dateStartString = jsonObject.get("dateStart").getAsString();
                        String dateEndString = jsonObject.get("dateEnd").getAsString();


                        LocalDateTime dateStart = LocalDateTime.parse(dateStartString, DateTimeFormatter.ISO_DATE_TIME);
                        LocalDateTime dateEnd = LocalDateTime.parse(dateEndString, DateTimeFormatter.ISO_DATE_TIME);

                        periods.add(new SleepPeriodVO(dateStart, dateEnd, LocalDateTime.now(), userVO));
                    }

                    callback.onSuccess(periods);
                }, error -> Snackbar.make(view, "Erro ao buscar periodos", Snackbar.LENGTH_SHORT).show()) {

            @Override
            public Map<String, String> getHeaders() {
                HashMap<String, String> headers = createBasicHeaderAuth(userVO);
                headers.put("Content-Type", "application/json");

                return headers;
            }

            @Override
            protected Response<String> parseNetworkResponse(NetworkResponse response) {
                String utf8 = new String(response.data, StandardCharsets.UTF_8);

                return Response.success(utf8, HttpHeaderParser.parseCacheHeaders(response));
            }
        };

        ConnectionClient.getInstance(context).addToRequestQueue(stringRequest);

    }
}
