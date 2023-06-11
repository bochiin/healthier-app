package com.oshiri.healthier.ui.weight;

import android.content.Context;
import android.view.View;

import androidx.lifecycle.ViewModel;

import com.oshiri.healthier.databinding.FragmentInsertWeightBinding;
import com.oshiri.healthier.domain.useCases.SaveWeightUseCase;
import com.oshiri.healthier.domain.utils.TextInputLayoutUtils;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.health.WeightVO;

import org.json.JSONException;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class WeightViewModel extends ViewModel {

    private final SaveWeightUseCase saveWeightUseCase = new SaveWeightUseCase();

    public View.OnClickListener saveWeightRecord(FragmentInsertWeightBinding binding, Context context, PatientVO patientVO){
        return view -> {
            try {
                LocalDateTime dateOfBirth = TextInputLayoutUtils.getLocalDateTime(binding.dateWeightField);
                Double weight = Double.parseDouble(TextInputLayoutUtils.getValue(binding.weight));

                saveWeightUseCase.invoke(context, new WeightVO(weight, patientVO, dateOfBirth));
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        };
    }

}