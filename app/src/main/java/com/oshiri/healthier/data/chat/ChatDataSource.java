package com.oshiri.healthier.data.chat;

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
import com.oshiri.healthier.data.health.ChatCallback;
import com.oshiri.healthier.domain.vo.DoctorVO;
import com.oshiri.healthier.domain.vo.MessageVO;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.UserVO;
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

public class ChatDataSource extends BaseDataSource {

    public static final String URL_SEND_MESSAGE = BASE_URL + "api/message";
    public static final String URL_GET_CREATE_CHAT = BASE_URL + "api/chat";

    public void getCreateChat(Context context, View view, UserVO userVO, UserVO doctorVO, ChatCallback chatCallback) {
        StringRequest stringRequest = new StringRequest(Request.Method.GET, URL_GET_CREATE_CHAT + userVO.getId() + "/" + doctorVO.getId(),
                response -> {
                    List<MessageVO> messages = new ArrayList<>();

                    JsonElement jsonElement = JsonParser.parseString(response);

                    for (JsonElement element : jsonElement.getAsJsonArray()) {
                        JsonObject jsonObject = element.getAsJsonObject();

                        String content = jsonObject.get("content").getAsString();
                        Long id = jsonObject.getAsJsonObject("userSent").get("id").getAsLong();
                        String timeSentString = jsonObject.get("timeSent").getAsString();

                        LocalDateTime timeSent = LocalDateTime.parse(timeSentString, DateTimeFormatter.ISO_DATE_TIME);

                        messages.add(new MessageVO(content, timeSent.toString(), id.equals(userVO.getId()) ? userVO : doctorVO));
                    }

                    chatCallback.onSuccess(messages);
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

    public void sendMessage(MessageVO message, View view, Context context, ChatCallback chatCallback) throws JSONException {

        JSONObject json = toJson(message);
        JsonObjectRequest sr = new JsonObjectRequest(Request.Method.POST, URL_SEND_MESSAGE, json,
                response -> {
                    chatCallback.onSuccess(List.of(message));
                },
                error -> Snackbar.make(view, getErrorRequestMessage(error, "Erro ao enviar mensagem"), Snackbar.LENGTH_SHORT).show()

        ){
            @Override
            public Map<String, String> getHeaders() {
                HashMap<String, String> headers = createBasicHeaderAuth(message.getUserSent());
                headers.put("Content-Type", "application/json");

                return headers;
            }
        };

        ConnectionClient.getInstance(context).addToRequestQueue(sr);
    }

}
