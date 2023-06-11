package com.oshiri.healthier.ui.weight;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.oshiri.healthier.databinding.FragmentInsertSleepPeriodBinding;
import com.oshiri.healthier.databinding.FragmentInsertWeightBinding;
import com.oshiri.healthier.ui.sleepPeriod.SleepPeriodViewModel;

public class InsertWeightFragment extends Fragment {

    private FragmentInsertWeightBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        WeightViewModel weightViewModel = new ViewModelProvider(this).get(WeightViewModel.class);

        binding = FragmentInsertWeightBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}