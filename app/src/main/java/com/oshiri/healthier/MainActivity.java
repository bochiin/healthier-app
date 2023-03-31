package com.oshiri.healthier;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.oshiri.healthier.R;
import com.oshiri.healthier.databinding.ActivityMainBinding;
import com.oshiri.healthier.ui.login.LoginFragment;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportActionBar().hide();

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        BottomNavigationView navView = findViewById(R.id.nav_view);
        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(R.id.navigation_home, R.id.navigation_chat, R.id.navigation_notificacoes)
                .build();

        View configurations = findViewById(R.id.configuration);
        configurations.setOnClickListener(expandMenu);

        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_activity_main);
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        NavigationUI.setupWithNavController(navView, navController);

    }

    View.OnClickListener expandMenu = view -> {
        PopupMenu popupMenu = new PopupMenu(view.getContext(), binding.configuration);

        popupMenu.setOnMenuItemClickListener(item -> {
            switch (item.getItemId()) {
                case R.id.navigation_home:
                    Toast.makeText(this, "Home clicked", Toast.LENGTH_SHORT).show();
                    return true;
                case R.id.navigation_notificacoes:
                    Toast.makeText(this, "Notificações clicked", Toast.LENGTH_SHORT).show();
                    return true;
                case R.id.navigation_chat:
                    Toast.makeText(this, "Chat clicked", Toast.LENGTH_SHORT).show();
                    return true;
            }

            return false;
        });

        popupMenu.inflate(R.menu.menu_configuracoes);
        popupMenu.show();
    };
}