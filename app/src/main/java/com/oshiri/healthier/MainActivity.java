package com.oshiri.healthier;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.oshiri.healthier.data.health.HealthDataManager;
import com.oshiri.healthier.databinding.ActivityMainBinding;
import com.oshiri.healthier.domain.vo.PatientVO;
import com.oshiri.healthier.domain.vo.UserVO;
import com.oshiri.healthier.ui.settings.SettingsActivity;
import com.oshiri.healthier.ui.weight.WeightActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        PatientVO patient = (PatientVO) getIntent().getExtras().getSerializable(UserVO.ID_KEY);
        Bundle extras = getIntent().getExtras();

        // Iniciando comunicação passiva com a API
        HealthDataManager.getInstance(this, patient);

        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();

        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        BottomNavigationView navView = findViewById(R.id.nav_view);
        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        AppBarConfiguration appBarConfiguration =
                new AppBarConfiguration.Builder(R.id.navigation_home, R.id.navigation_chat, R.id.navigation_notificacoes).build();

        binding.configuration.setOnClickListener(v -> {
            Intent intent = new Intent(this, SettingsActivity.class);
            intent.putExtras(extras);

            startActivity(intent);
        });

        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_activity_main);
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        NavigationUI.setupWithNavController(navView, navController);
    }

}