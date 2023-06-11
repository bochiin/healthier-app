package com.oshiri.healthier.ui.sleepPeriod;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.oshiri.healthier.databinding.ActivitySleepPeriodBinding;

public class SleepPeriodActivity extends AppCompatActivity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();

        ActivitySleepPeriodBinding binding = ActivitySleepPeriodBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
    }

}