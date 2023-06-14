package com.oshiri.healthier.data;

import com.android.volley.VolleyError;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.oshiri.healthier.domain.vo.MessageVO;
import com.oshiri.healthier.domain.vo.health.ECGVO;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.UserVO;
import com.oshiri.healthier.domain.vo.health.SleepPeriodVO;
import com.oshiri.healthier.domain.vo.health.WeightVO;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;

public abstract class BaseDataSource {

    protected static final String BASE_URL = "http://192.168.0.106:8080/";
//    public static final String BASE_URL = "http://192.168.15.9:8080/";

//    public static final String BASE_URL = "http://10.0.2.2:8080/";

    protected static HashMap<String, String> createBasicHeaderAuth(UserVO userVO) {
        HashMap<String, String> headers = new HashMap<>();
        headers.put("Authorization", "Bearer " + userVO.getToken());
        return headers;
    }

    static class LocalDateAdapter implements JsonSerializer<LocalDate> {
        public JsonElement serialize(LocalDate date, Type typeOfSrc, JsonSerializationContext context) {
            return new JsonPrimitive(date.format(DateTimeFormatter.ISO_LOCAL_DATE)); // "yyyy-mm-dd"
        }
    }

    static class LocalTimeAdapter implements JsonSerializer<LocalTime> {
        public JsonElement serialize(LocalTime time, Type typeOfSrc, JsonSerializationContext context) {
            return new JsonPrimitive(time.format(DateTimeFormatter.ISO_LOCAL_TIME));
        }
    }

    static class LocalDateTimeAdapter implements JsonSerializer<LocalDateTime> {
        public JsonElement serialize(LocalDateTime time, Type typeOfSrc, JsonSerializationContext context) {
            return new JsonPrimitive(time.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
        }
    }

    private static final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
            .registerTypeAdapter(LocalTime.class, new LocalTimeAdapter())
            .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
            .create();

    public JSONObject toJson(PatientVO patientVO) throws JSONException {
        JSONObject jsonObject = new JSONObject(gson.toJson(patientVO));
        jsonObject.put("type", "patient");
        return jsonObject;
    }

    public JSONObject toJson(WeightVO weight) throws JSONException {
        return new JSONObject(gson.toJson(weight));
    }

    public JSONObject toJson(SleepPeriodVO sleep) throws JSONException {
        return new JSONObject(gson.toJson(sleep));
    }

    public JSONArray toJson(List<ECGVO> ecgvo) throws JSONException {
        return new JSONArray(gson.toJson(ecgvo));
    }

    public JSONObject toJson(MessageVO message) throws JSONException {
        JSONObject jsonObject = new JSONObject(gson.toJson(message));
        String typeUser = message.getUserSent() instanceof PatientVO ? "patient" : "doctor";
        jsonObject.getJSONObject("userSent").put("type", typeUser);

        return jsonObject;
    }

    protected static String getErrorRequestMessage(VolleyError error, String msgDefault) {
        String msgError = new String(error.networkResponse.data, StandardCharsets.UTF_8);
        return msgError.isBlank() ? msgDefault : msgError;
    }

}
