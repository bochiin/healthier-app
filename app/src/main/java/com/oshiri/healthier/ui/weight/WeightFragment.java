package com.oshiri.healthier.ui.weight;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.oshiri.healthier.R;
import com.oshiri.healthier.databinding.FragmentWeightBinding;
import com.oshiri.healthier.ui.sleepPeriod.InsertSleepPeriodFragment;

public class WeightFragment extends Fragment {

    private FragmentWeightBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        WeightViewModel weightViewModel = new ViewModelProvider(this).get(WeightViewModel.class);

        binding = FragmentWeightBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        binding.btnAddWeight.setOnClickListener(weightViewModel.goToInsertWeightFragment(requireActivity()));

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}