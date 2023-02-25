package com.oshiri.healthier;

import android.os.Bundle;
import android.view.View;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.oshiri.healthier.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getSupportActionBar().hide();
        setContentView(R.layout.fragment_cadastro);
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
        MaterialToolbar topAppBar = (MaterialToolbar) findViewById(R.id.topAppBar);
        if (topAppBar != null)
            topAppBar.setTitle(nomeTela);
    }

}