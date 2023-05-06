package com.oshiri.healthier;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.oshiri.healthier.data.health.ECGDataSource;
import com.oshiri.healthier.databinding.ActivityMainBinding;
import com.oshiri.healthier.domain.vo.ECGVO;
import com.oshiri.healthier.domain.vo.UserVO;
import com.oshiri.healthier.ui.configuracoes.ConfigurationActivity;

import org.json.JSONException;

import java.util.concurrent.TimeUnit;

public class MainActivity extends AppCompatActivity {

    private static Handler handleRefreshSmartwatchData;
    private final ECGDataSource ecgDataSource = new ECGDataSource();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        initHandlerSmartwatch(this, getIntent(), ecgDataSource);

        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();

        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        BottomNavigationView navView = findViewById(R.id.nav_view);
        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        AppBarConfiguration appBarConfiguration =
                new AppBarConfiguration.Builder(R.id.navigation_home, R.id.navigation_chat, R.id.navigation_notificacoes).build();

        View configurations = findViewById(R.id.configuration);
        configurations.setOnClickListener(expandMenu);

        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_activity_main);
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        NavigationUI.setupWithNavController(navView, navController);

    }

    /**
     *  TODO Simular dados sendo recebidos por bluetooth
     * @param context
     * @param intent
     */
    private static void initHandlerSmartwatch(Context context, Intent intent, ECGDataSource ecgDataSource) {
        UserVO user = (UserVO) intent.getExtras().getSerializable(UserVO.ID_KEY);

        handleRefreshSmartwatchData = new Handler(Looper.getMainLooper());
        handleRefreshSmartwatchData.postDelayed(() -> {
            try {
                ecgDataSource.saveRecord(context, new ECGVO(user, 2, 2));
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }, TimeUnit.SECONDS.toMillis(10));
    }

    View.OnClickListener expandMenu = view -> startActivity(new Intent(MainActivity.this, ConfigurationActivity.class));
}