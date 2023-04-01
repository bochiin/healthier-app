package com.oshiri.healthier.ui.configuracoes;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.oshiri.healthier.databinding.FragmentConfiguracoesBinding;
import com.oshiri.healthier.ui.login.LoginActivity;

public class ConfigurationActivity extends AppCompatActivity {

    private FragmentConfiguracoesBinding binding;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();

        binding = FragmentConfiguracoesBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.signOut.setOnClickListener(logout);
    }

    View.OnClickListener logout = view -> startActivity(new Intent(ConfigurationActivity.this, LoginActivity.class));
}
