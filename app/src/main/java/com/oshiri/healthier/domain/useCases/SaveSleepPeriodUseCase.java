package com.oshiri.healthier.domain.useCases;

import android.content.Context;
import android.view.View;

import com.oshiri.healthier.data.health.SleepPeriodDataSource;
import com.oshiri.healthier.domain.vo.health.SleepPeriodVO;

import org.json.JSONException;

public class SaveSleepPeriodUseCase {

    private final SleepPeriodDataSource sleepPeriodDataSource = new SleepPeriodDataSource();

    public void invoke(Context context, View view, SleepPeriodVO sleepPeriod) throws JSONException {
        sleepPeriodDataSource.saveRecord(context, view, sleepPeriod);
    }

}
