package com.oshiri.healthier.domain.useCases;

import android.content.Context;
import android.view.View;

import com.oshiri.healthier.data.health.SleepPeriodCallback;
import com.oshiri.healthier.data.health.SleepPeriodDataSource;
import com.oshiri.healthier.domain.vo.PatientVO;

public class GetSleepPeriodUseCase {
    private final SleepPeriodDataSource sleepPeriodDataSource = new SleepPeriodDataSource();

    public void invoke(Context context, View view, PatientVO userVO, SleepPeriodCallback callback)  {
        sleepPeriodDataSource.getSleepPeriod(context, view, userVO, callback);
    }
}
