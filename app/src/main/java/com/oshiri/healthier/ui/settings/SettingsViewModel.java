package com.oshiri.healthier.ui.settings;

import android.content.Context;
import android.view.View;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;

import com.google.android.material.snackbar.Snackbar;
import com.oshiri.healthier.R;
import com.oshiri.healthier.data.cadastro.PatientDataSource;
import com.oshiri.healthier.databinding.FragmentInsertSleepPeriodBinding;
import com.oshiri.healthier.databinding.FragmentUpdatePasswordBinding;
import com.oshiri.healthier.domain.exceptions.ValidationException;
import com.oshiri.healthier.domain.useCases.UpdatePasswordUseCase;
import com.oshiri.healthier.domain.utils.TextInputLayoutUtils;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.health.SleepPeriodVO;
import com.oshiri.healthier.ui.sleepPeriod.InsertSleepPeriodFragment;

import org.json.JSONException;

import java.time.LocalDateTime;
import java.util.Objects;

public class SettingsViewModel extends ViewModel {

    final UpdatePasswordUseCase updatePasswordUseCase = new UpdatePasswordUseCase();

    public View.OnClickListener goToUpdatePassword(FragmentActivity fragmentActivity) {
        return view -> {
            UpdatePasswordFragment nextFrag = new UpdatePasswordFragment();
            fragmentActivity.getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_settings, nextFrag, "findSettingsFragment")
                    .addToBackStack(null)
                    .commit();
        };
    }

    public View.OnClickListener updatePassword(FragmentUpdatePasswordBinding binding, Context context, PatientVO patientVO){
        return view -> {
            try {
                String oldPassword = TextInputLayoutUtils.getValue(binding.oldPassword);
                String confirmPassword = TextInputLayoutUtils.getValue(binding.confirmPassword);
                String newPassword = TextInputLayoutUtils.getValue(binding.newPassword);

                updatePasswordUseCase.invoke(context, binding.getRoot(), patientVO, oldPassword, confirmPassword, newPassword);
            } catch (ValidationException e) {
                Snackbar.make(view, Objects.requireNonNull(e.getMessage()), Snackbar.LENGTH_SHORT).show();
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        };
    }

}