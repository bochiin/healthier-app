package com.oshiri.healthier.data.health;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import com.oshiri.healthier.domain.vo.ECGVO;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.UserVO;

import org.json.JSONException;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.concurrent.TimeUnit;

public class HealthDataManager {

    private static HealthDataManager instance;

    private final Handler handlerRefreshData;
    private final ECGDataSource ecgDataSource;

    private HealthDataManager(){
        this.handlerRefreshData = new Handler(Looper.getMainLooper());
        this.ecgDataSource = new ECGDataSource();
    }

    /**
     * Quando chamado pela primeira vez inicia handlers e começa a se comunica passivamente com a API
     * @param context
     * @param patient
     * @return Instância única do HealthDataManager
     */
    public static HealthDataManager getInstance(Context context, PatientVO patient){
        if (instance == null) {
            instance = new HealthDataManager();
            instance.initHandlerECGData(context, patient);
        }

        return instance;
    }

    /**
     * TODO Simular dados sendo recebidos por bluetooth
     * @param context
     * @param patient
     */
    private void initHandlerECGData(Context context, PatientVO patient) {
        Runnable timedTask = new Runnable() {

            @Override
            public void run() {
                try {
                    ecgDataSource.saveRecord(context, SmartwatchSimulator.getECGRecord(patient));
                } catch (JSONException | IOException e) {
                    throw new RuntimeException(e);
                }

//                if(true) {  // Cancelar execução da task
//                    handlerRefreshData.removeCallbacks(this);
//                    return;
//                }

                handlerRefreshData.postDelayed(this, TimeUnit.SECONDS.toMillis(10));
            }
        };

        handlerRefreshData.post(timedTask);
    }

}
