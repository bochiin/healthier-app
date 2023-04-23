package com.oshiri.healthier.data.healthConnect;

import static kotlin.jvm.internal.Reflection.createKotlinClass;

import android.content.Context;
import android.content.Intent;

import androidx.health.connect.client.HealthConnectClient;
import androidx.health.connect.client.PermissionController;
import androidx.health.connect.client.permission.HealthPermission;
import androidx.health.connect.client.records.BloodGlucoseRecord;
import androidx.health.connect.client.records.HeartRateRecord;
import androidx.health.connect.client.records.SleepSessionRecord;
import androidx.health.connect.client.records.StepsRecord;
import androidx.health.connect.client.records.WeightRecord;

import com.oshiri.healthier.domain.utils.KotlinUtilsIterop;

import java.util.Set;

public class HealthConnectManager {

    private static HealthConnectManager instance;

    private static HealthConnectClient healthConnectClient;
    private final KotlinUtilsIterop kotlinUtilsIterop = new KotlinUtilsIterop();

    private Context context;

    private static final Set<String> PERMISSIONS_REQUIRED = Set.of(
            HealthPermission.getReadPermission(createKotlinClass(StepsRecord.class)),
            HealthPermission.getWritePermission(createKotlinClass(StepsRecord.class)),
            HealthPermission.getReadPermission(createKotlinClass(SleepSessionRecord.class)),
            HealthPermission.getWritePermission(createKotlinClass(SleepSessionRecord.class)),
            HealthPermission.getReadPermission(createKotlinClass(WeightRecord.class)),
            HealthPermission.getWritePermission(createKotlinClass(WeightRecord.class)),
            HealthPermission.getReadPermission(createKotlinClass(HeartRateRecord.class)),
            HealthPermission.getWritePermission(createKotlinClass(HeartRateRecord.class)),
            HealthPermission.getReadPermission(createKotlinClass(BloodGlucoseRecord.class)),
            HealthPermission.getWritePermission(createKotlinClass(BloodGlucoseRecord.class))
    );

    private boolean permissionsGranted;

    private HealthConnectManager(Context context) {
        this.context = context;
        healthConnectClient = HealthConnectClient.getOrCreate(context);

        // initial Load
        hasAllPermissions(PERMISSIONS_REQUIRED);
    }

    public static synchronized HealthConnectManager getInstance(Context context) {
        if (instance == null)
            instance = new HealthConnectManager(context);

        return instance;
    }

    public void hasAllPermissions(Set<String> permissions) {
        healthConnectClient.getPermissionController().getGrantedPermissions(

            kotlinUtilsIterop.getContinuation((result, throwable) -> {
                if (throwable != null)
                    throw new RuntimeException(throwable);

                boolean alreadyContainsAllPermissions = permissions.containsAll(result);

                if (alreadyContainsAllPermissions) {
                    permissionsGranted = alreadyContainsAllPermissions;
                } else {
                    requestPermissionsActivityContract(permissions);
                }

            })
        );
    }

    public Intent requestPermissionsActivityContract(Set<String> permissions){
        return PermissionController.createRequestPermissionResultContract().createIntent(context, permissions);
    }

}
