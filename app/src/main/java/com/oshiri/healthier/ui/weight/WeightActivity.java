package com.oshiri.healthier.ui.weight;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.oshiri.healthier.databinding.FragmentSleepPeriodBinding;
import com.oshiri.healthier.databinding.FragmentWeightBinding;
import com.oshiri.healthier.ui.sleepPeriod.SleepPeriodViewModel;

public class WeightActivity extends AppCompatActivity {

    private FragmentWeightBinding binding;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        WeightViewModel sleepPeriodViewModel = new ViewModelProvider(this).get(WeightViewModel.class);

        binding = FragmentWeightBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        return root;
    }

}