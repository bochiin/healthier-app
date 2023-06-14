package com.oshiri.healthier.ui.weight;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.oshiri.healthier.databinding.ActivityWeightBinding;

public class WeightActivity extends AppCompatActivity {

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();

        ActivityWeightBinding binding = ActivityWeightBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
    }

}