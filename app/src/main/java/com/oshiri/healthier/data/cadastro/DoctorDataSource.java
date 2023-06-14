package com.oshiri.healthier.data.cadastro;

import android.content.Context;
import android.view.View;

import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.toolbox.HttpHeaderParser;
import com.android.volley.toolbox.StringRequest;
import com.google.android.material.snackbar.Snackbar;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.oshiri.healthier.data.BaseDataSource;
import com.oshiri.healthier.data.ConnectionClient;
import com.oshiri.healthier.domain.useCases.UsersCallback;
import com.oshiri.healthier.domain.vo.DoctorVO;
import com.oshiri.healthier.domain.vo.UserVO;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class DoctorDataSource extends BaseDataSource {
    public static final String URL_CONSULT_USERS = BASE_URL + "api/associationPatient/";

    public void getUsers(Context context, View view, UserVO userVO, UsersCallback callback) {
        StringRequest stringRequest = new StringRequest(Request.Method.GET, URL_CONSULT_USERS + userVO.getId(),
                response -> {

                    JsonObject jsonObject = JsonParser.parseString(response).getAsJsonObject();

                    JsonObject doctorJson = jsonObject.get("doctor").getAsJsonObject();
                    Long id = doctorJson.get("id").getAsLong();
                    String name = doctorJson.get("name").getAsString();
                    String surname = doctorJson.get("surname").getAsString();
                    String email = doctorJson.get("email").getAsString();

                    DoctorVO doctor = new DoctorVO(name, surname, email, "", "");
                    doctor.setId(id);

                    callback.onSuccess(List.of(doctor));
                }, error -> Snackbar.make(view, "Erro ao buscar usuários", Snackbar.LENGTH_SHORT).show()) {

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
