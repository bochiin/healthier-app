package com.oshiri.healthier.ui.weight;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.oshiri.healthier.databinding.ActivitySleepPeriodBinding;
import com.oshiri.healthier.databinding.ActivityWeightBinding;
import com.oshiri.healthier.databinding.FragmentSleepPeriodBinding;
import com.oshiri.healthier.databinding.FragmentWeightBinding;
import com.oshiri.healthier.ui.sleepPeriod.SleepPeriodViewModel;

public class WeightActivity extends AppCompatActivity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();

        ActivityWeightBinding binding = ActivityWeightBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
    }

}