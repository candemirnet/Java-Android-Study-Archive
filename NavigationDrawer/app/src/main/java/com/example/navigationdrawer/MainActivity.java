package com.example.navigationdrawer;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.Navigation;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {

    private Toolbar myToolbar;
    private NavigationView navigationView;
    private DrawerLayout drawerLayout;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.drawer), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Kaydirma hareketi ile acilan menudur
        // Varsayilan toolbari kabul etmez ozellestirme gerekir
        navigationView = findViewById(R.id.navView);
        drawerLayout = findViewById(R.id.drawer);
        myToolbar = findViewById(R.id.myToolbar);




        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager().findFragmentById(R.id.nav_host_fragment);// XML deki Id yi bulmak icin
        NavigationUI.setupWithNavController(navigationView, navHostFragment.getNavController()); // NavigationView ilw navhostfragment i eslestirmek icin

        myToolbar.setTitle("Baslik");
        // Toolbarda 3 cizgi olusmasi icin gerekli kod parcasi
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawerLayout, myToolbar, 0 ,0);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // navigationView baslik ekleme
        View header = navigationView.inflateHeaderView(R.layout.drawer_header);
        TextView txtHeader = header.findViewById(R.id.textViewHeader);
        txtHeader.setText("Merhaba");
    }

    @Override
    public void onBackPressed() {

        if(drawerLayout.isDrawerOpen(GravityCompat.START)){

            drawerLayout.closeDrawer(GravityCompat.START);

        }else{
            super.onBackPressed();
        }


    }
}