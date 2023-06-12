package com.oshiri.healthier.ui.weight;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.oshiri.healthier.databinding.FragmentInsertWeightBinding;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.UserVO;
import com.oshiri.healthier.ui.UtilsViewModel;

public class InsertWeightFragment extends Fragment {

    private FragmentInsertWeightBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        PatientVO patientVO = (PatientVO) getActivity().getIntent().getExtras().get(UserVO.ID_KEY);
        WeightViewModel weightViewModel = new ViewModelProvider(this).get(WeightViewModel.class);

        binding = FragmentInsertWeightBinding.inflate(inflater, container, false);

        Context context = requireActivity().getApplicationContext();
        binding.btnSaveWeight.setOnClickListener(weightViewModel.saveWeightRecord(binding, context, patientVO));
        binding.dateWeightField.setOnClickListener(UtilsViewModel.openDatePicker(binding.dateWeightField, "Insira data do peso", requireActivity()));

        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}