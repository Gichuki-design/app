package com.example.bottonnav;

import android.os.Bundle;
import android.view.MenuItem;


import com.example.bottonnav.ui.dashboard.DashboardFragment;
import com.example.bottonnav.ui.home.HomeFragment;
import com.example.bottonnav.ui.notifications.NotificationsFragment;
import com.example.bottonnav.ui.profile.ProfileFragment;
import com.example.bottonnav.ui.trial.TrialFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.example.bottonnav.ui.form.FormFragment;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;



import com.example.bottonnav.databinding.ActivityMainBinding;
import com.google.android.material.navigation.NavigationBarView;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());



        BottomNavigationView navView = findViewById(R.id.nav_view);

        navView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                Fragment f=null;
                if(menuItem.getItemId()==R.id.navigation_home){
                    f= new HomeFragment();
                }
                if(menuItem.getItemId()==R.id.navigation_dashboard){
                    f= new DashboardFragment();
                }
                if(menuItem.getItemId()==R.id.navigation_notifications){
                    f= new NotificationsFragment();
                }
                if(menuItem.getItemId()==R.id.navigation_form){
                    f= new FormFragment();
                }
                if (menuItem.getItemId()==R.id.navigation_profile){
                    f= new ProfileFragment();
                }
                if (menuItem.getItemId()==R.id.navigation_trial){
                    f=new TrialFragment();
                }




                return false;
            }
        });


        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        AppBarConfiguration appBarConfiguration = new AppBarConfiguration.Builder(
                R.id.navigation_home, R.id.navigation_dashboard, R.id.navigation_notifications,R.id.navigation_form,R.id.navigation_profile,R.id.navigation_trial)
                .build();
        NavController navController = Navigation.findNavController(this, R.id.nav_host_fragment_activity_main);
        NavigationUI.setupActionBarWithNavController(this, navController, appBarConfiguration);
        NavigationUI.setupWithNavController(binding.navView, navController);
    }

}