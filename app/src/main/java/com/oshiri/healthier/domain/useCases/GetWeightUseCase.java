package com.oshiri.healthier.domain.useCases;

import android.content.Context;
import android.view.View;

import com.oshiri.healthier.data.health.WeightCallback;
import com.oshiri.healthier.data.health.WeightDataSource;
import com.oshiri.healthier.domain.vo.PatientVO;

public class GetWeightUseCase {

    private final WeightDataSource weightDataSource = new WeightDataSource();

    public void invoke(Context context, View view, PatientVO userVO, WeightCallback callback)  {
        weightDataSource.getWeightRecords(context, view, userVO, callback);
    }

}
