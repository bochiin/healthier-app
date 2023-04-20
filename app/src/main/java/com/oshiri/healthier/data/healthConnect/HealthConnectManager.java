package com.oshiri.healthier.data.healthConnect;

import android.content.Context;

import androidx.health.connect.client.HealthConnectClient;

public class HealthConnectManager {

    private static HealthConnectClient healthConnectClient;
    private static HealthConnectManager instance;

    private HealthConnectManager(Context context) {
        healthConnectClient = HealthConnectClient.getOrCreate(context);
    }

    public static synchronized HealthConnectManager getInstance(Context context) {
        if (instance == null)
            instance = new HealthConnectManager(context);

        return instance;
    }

}
