package com.oshiri.healthier.domain.useCases;

import android.content.Context;
import android.view.View;

import androidx.constraintlayout.widget.ConstraintLayout;

import com.oshiri.healthier.data.health.WeightDataSource;
import com.oshiri.healthier.domain.vo.health.WeightVO;

import org.json.JSONException;

public class SaveWeightUseCase {

    private final WeightDataSource weightDataSource = new WeightDataSource();

    public void invoke(Context context, View view, WeightVO weight) throws JSONException {
        weightDataSource.saveRecord(context, view, weight);
    }

}
