package com.example.practica;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {
    DrawerLayout drawerlayout;
    NavigationView navigationview;
    TextView mainText;
    Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        drawerlayout = findViewById(R.id.drawer_layout);
        navigationview = findViewById(R.id.navigation_view);
        mainText = findViewById(R.id.main_text);
        toolbar = findViewById(R.id.toolbar);

        setSupportActionBar(toolbar);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawerlayout, toolbar, R.string.open, R.string.close);

        drawerlayout.addDrawerListener(toggle);
        toggle.syncState();

        navigationview.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                drawerlayout.closeDrawers();
                int id = menuItem.getItemId();
                if (id==R.id.nav_inicio){
                    mainText.setText("Estoy en el Inicio ");
                }else if (id == R.id.nav_listview){
                    Intent pasar = new Intent(MainActivity.this, ListViewActivity.class);
                    startActivity(pasar);
                    Toast.makeText(MainActivity.this, "Estoy en ListView", Toast.LENGTH_LONG).show();
                } else if (id == R.id.nav_recyclerview) {
                    Intent pass = new Intent(MainActivity.this, RecyclerViewActivity.class);
                    startActivity(pass);
                }
                return true;
            }
        });
    }
}