package com.oshiri.healthier.ui.weight;

import android.content.Context;
import android.view.View;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;

import com.oshiri.healthier.R;
import com.oshiri.healthier.data.health.WeightCallback;
import com.oshiri.healthier.databinding.FragmentInsertWeightBinding;
import com.oshiri.healthier.domain.useCases.GetWeightUseCase;
import com.oshiri.healthier.domain.useCases.SaveWeightUseCase;
import com.oshiri.healthier.domain.utils.TextInputLayoutUtils;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.health.WeightVO;

import org.json.JSONException;

import java.time.LocalDateTime;
import java.time.LocalTime;

public class WeightViewModel extends ViewModel {

    private final SaveWeightUseCase saveWeightUseCase = new SaveWeightUseCase();
    private final GetWeightUseCase getWeightUseCase = new GetWeightUseCase();

    public View.OnClickListener goToInsertWeightFragment(FragmentActivity fragmentActivity) {
        return view -> {
            InsertWeightFragment nextFrag = new InsertWeightFragment();
            fragmentActivity.getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_weight, nextFrag, "findWeightFragment")
                    .addToBackStack(null)
                    .commit();
        };
    }

    public View.OnClickListener saveWeightRecord(FragmentInsertWeightBinding binding, Context context, PatientVO patientVO){
        return view -> {
            try {
                LocalDateTime dateWeight = LocalDateTime.of(TextInputLayoutUtils.getLocalDate(binding.dateWeightField), LocalTime.MIN);
                Double weight = Double.parseDouble(TextInputLayoutUtils.getValue(binding.weight));

                saveWeightUseCase.invoke(context, binding.getRoot(), new WeightVO(weight, patientVO, dateWeight));
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        };
    }

    public void getDataWeight(Context context, View view, PatientVO userVO, WeightCallback weightCallback) {
        getWeightUseCase.invoke(context, view, userVO, weightCallback);
    }

}