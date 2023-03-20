package com.oshiri.healthier.data;

import android.content.Context;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;

public class ConnectionClient {

    private static ConnectionClient instance;
    private final RequestQueue requestQueue;

    private ConnectionClient(Context context) {
        requestQueue = Volley.newRequestQueue(context.getApplicationContext());
    }

    public static synchronized ConnectionClient getInstance(Context context) {
        if (instance == null)
            instance = new ConnectionClient(context);

        return instance;
    }

    public <T> void addToRequestQueue(Request<T> req) {
        requestQueue.add(req);
    }

}
