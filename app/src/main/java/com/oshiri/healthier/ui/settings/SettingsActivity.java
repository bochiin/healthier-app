package com.oshiri.healthier.ui.settings;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.oshiri.healthier.databinding.FragmentSettingsBinding;
import com.oshiri.healthier.ui.login.LoginActivity;

public class SettingsActivity extends AppCompatActivity {

    private FragmentSettingsBinding binding;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();

        binding = FragmentSettingsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        SettingsViewModel settingsViewModel = new ViewModelProvider(this).get(SettingsViewModel.class);

        binding.updatePasswordBox.setOnClickListener(settingsViewModel.goToUpdatePassword(this));
        binding.signOut.setOnClickListener(logout);
    }

    View.OnClickListener logout = view -> startActivity(new Intent(SettingsActivity.this, LoginActivity.class));

}
