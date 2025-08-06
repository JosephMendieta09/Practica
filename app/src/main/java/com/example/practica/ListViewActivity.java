package com.example.practica;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class ListViewActivity extends AppCompatActivity {
    ListView listUsuarios;
    String[] usu = {"Carlos", "Maikol", "Diablito", "Jerjes", "Manuel", "Gordon", "Mamani"};
    Button volver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_view);

        listUsuarios = findViewById(R.id.list_view);
        ArrayAdapter<String> lol = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, usu);
        listUsuarios.setAdapter(lol);

        volver = findViewById(R.id.btnVolver);
        volver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent put = new Intent(ListViewActivity.this, MainActivity.class);
                startActivity(put);
            }
        });
    }
}