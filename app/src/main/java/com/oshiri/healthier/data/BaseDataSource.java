package com.oshiri.healthier.data;

import com.oshiri.healthier.domain.vo.UserVO;

import java.util.HashMap;

public abstract class BaseDataSource {

//    public static final String BASE_URL = "http://192.168.0.106:8080/";
//    public static final String BASE_URL = "http://192.168.15.9:8080/";

    public static final String BASE_URL = "http://10.0.2.2:8080/";

    protected static HashMap<String, String> createBasicHeaderAuth(UserVO userVO) {
        HashMap<String, String> headers = new HashMap<>();
        headers.put("Authorization", "Bearer " + userVO.getToken());
        return headers;
    }
}
