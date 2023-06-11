package com.oshiri.healthier.ui.sleepPeriod;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.oshiri.healthier.databinding.FragmentInsertSleepPeriodBinding;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.UserVO;
import com.oshiri.healthier.ui.UtilsViewModel;

public class InsertSleepPeriodFragment extends Fragment {

    private FragmentInsertSleepPeriodBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        PatientVO patientVO = (PatientVO) getActivity().getIntent().getExtras().get(UserVO.ID_KEY);
        SleepPeriodViewModel sleepPeriodViewModel = new ViewModelProvider(this).get(SleepPeriodViewModel.class);

        binding = FragmentInsertSleepPeriodBinding.inflate(inflater, container, false);

        Context context = requireActivity().getApplicationContext();
        binding.btnSaveSleep.setOnClickListener(sleepPeriodViewModel.saveSleepPeriodRecord(binding, context, patientVO));
        binding.dateSleepEndField.setOnClickListener(UtilsViewModel.openDateTimePicker(binding.dateSleepEndField, "Insira data de início", requireActivity()));
        binding.dateSleepStartField.setOnClickListener(UtilsViewModel.openDateTimePicker(binding.dateSleepStartField, "Insira data de fim", requireActivity()));

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }

}