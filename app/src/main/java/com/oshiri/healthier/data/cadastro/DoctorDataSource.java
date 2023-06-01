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
    public static final String URL_CONSULT_USERS = BASE_URL + "api/users";

    public void getUsers(Context context, View view, UserVO userVO, UsersCallback callback) {
        StringRequest stringRequest = new StringRequest(Request.Method.GET, URL_CONSULT_USERS,
                response -> {
                    List<UserVO> users = new ArrayList<>();

                    JsonElement jsonElement = JsonParser.parseString(response);

                    for (JsonElement element : jsonElement.getAsJsonArray()) {
                        JsonObject jsonObject = element.getAsJsonObject();

                        Long id = jsonObject.get("id").getAsLong();
                        String name = jsonObject.get("name").getAsString();
                        String surname = jsonObject.get("surname").getAsString();
                        String email = jsonObject.get("email").getAsString();

                        UserVO user = new DoctorVO(name, surname, email, "", "");
                        user.setId(id);

                        if(!Objects.equals(user.getId(), userVO.getId()))
                            users.add(user);
                    }

                    callback.onSuccess(users);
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
