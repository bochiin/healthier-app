package com.oshiri.healthier.ui.sleepPeriod;

import android.content.Context;
import android.view.View;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;

import com.oshiri.healthier.R;
import com.oshiri.healthier.data.health.SleepPeriodCallback;
import com.oshiri.healthier.databinding.FragmentInsertSleepPeriodBinding;
import com.oshiri.healthier.domain.useCases.GetSleepPeriodUseCase;
import com.oshiri.healthier.domain.useCases.SaveSleepPeriodUseCase;
import com.oshiri.healthier.domain.utils.TextInputLayoutUtils;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.health.SleepPeriodVO;

import org.json.JSONException;

import java.time.LocalDateTime;

public class SleepPeriodViewModel extends ViewModel {

    private final SaveSleepPeriodUseCase sleepPeriodUseCase = new SaveSleepPeriodUseCase();

    private final GetSleepPeriodUseCase getSleepPeriodUseCase = new GetSleepPeriodUseCase();

    public View.OnClickListener goToInsertSleepPeriodFragment(FragmentActivity fragmentActivity) {
        return view -> {
            InsertSleepPeriodFragment nextFrag = new InsertSleepPeriodFragment();
            fragmentActivity.getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_sleep_period, nextFrag, "findSleepPeriodFragment")
                    .addToBackStack(null)
                    .commit();
        };
    }

    public View.OnClickListener saveSleepPeriodRecord(FragmentInsertSleepPeriodBinding binding, Context context, PatientVO patientVO){
        return view -> {
            try {
                LocalDateTime dateSleepStartField = TextInputLayoutUtils.getLocalDateTime(binding.dateSleepStartField);
                LocalDateTime dateSleepEndField = TextInputLayoutUtils.getLocalDateTime(binding.dateSleepEndField);

                sleepPeriodUseCase.invoke(context, binding.getRoot(), new SleepPeriodVO(dateSleepStartField, dateSleepEndField, LocalDateTime.now(), patientVO));
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        };
    }

    public void getDataPeriods(Context context, View view, PatientVO userVO, SleepPeriodCallback sleepPeriodCallback) {
        getSleepPeriodUseCase.invoke(context, view, userVO, sleepPeriodCallback);
    }
}