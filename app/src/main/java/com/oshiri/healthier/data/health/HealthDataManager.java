package com.oshiri.healthier.data.health;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import com.oshiri.healthier.domain.vo.ECGVO;
import com.oshiri.healthier.domain.vo.UserVO;

import org.json.JSONException;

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
     * @param user
     * @return Instância única do HealthDataManager
     */
    public static HealthDataManager getInstance(Context context, UserVO user){
        if (instance == null) {
            instance = new HealthDataManager();
            instance.initHandlerECGData(context, user);
        }

        return instance;
    }

    /**
     * TODO Simular dados sendo recebidos por bluetooth
     * @param context
     * @param user
     */
    private void initHandlerECGData(Context context, UserVO user) {
        Runnable timedTask = new Runnable() {

            @Override
            public void run() {
                try {
                    ecgDataSource.saveRecord(context, new ECGVO(user, BigDecimal.valueOf(2), LocalTime.now()));
                } catch (JSONException e) {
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
