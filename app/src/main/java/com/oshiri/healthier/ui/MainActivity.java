package com.oshiri.healthier.ui;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.oshiri.healthier.R;
import com.oshiri.healthier.domain.utils.LoginUtils;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getSupportActionBar().hide();
        setContentView(R.layout.activity_main);

        SharedPreferences keys = LoginUtils.getSharedPreferences(this.getApplicationContext());
        String username = keys.getString("username", "");
        System.out.println(username);

//        LoginFragment loginFragment = new LoginFragment();
//
//        FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
//        ft.add(R.id.fragment_login, loginFragment);
//        ft.commit();

//        getSupportActionBar().hide();
//
//        com.oshiri.healthier.databinding.ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
//        setContentView(binding.getRoot());

//        BottomNavigationView navView = findViewById(R.id.nav_view);
        
//        // Passing each menu ID as a set of Ids because each
//        // menu should be considered as top level destinations.
//        AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(
//                R.id.navigation_home, 
//                R.id.navigation_notificacoes, 
//                R.id.navigation_chat
//        ).build();
//
//        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_activity_main);
//        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
//        NavigationUI.setupWithNavController(binding.navView, navController);

//        navView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
//            @Override
//            public void onLayoutChange(View view, int i, int i1, int i2, int i3, int i4, int i5, int i6, int i7) {
//                MaterialToolbar topAppBar = (MaterialToolbar) findViewById(R.id.topAppBar);
//                if (topAppBar != null)
//                    topAppBar.setTitle("aaa");
//            }
//        });

    }

    public void atualizarTituloTela(CharSequence nomeTela){
//        MaterialToolbar topAppBar = (MaterialToolbar) findViewById(R.id.topAppBar);
//        if (topAppBar != null)
//            topAppBar.setTitle(nomeTela);
    }

}