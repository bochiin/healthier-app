package com.oshiri.healthier.ui.sleepPeriod;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.oshiri.healthier.databinding.ActivityMainBinding;
import com.oshiri.healthier.databinding.ActivitySleepPeriodBinding;
import com.oshiri.healthier.databinding.FragmentRegisterBinding;
import com.oshiri.healthier.databinding.FragmentSleepPeriodBinding;

public class SleepPeriodActivity extends AppCompatActivity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();

        ActivitySleepPeriodBinding binding = ActivitySleepPeriodBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
    }

}