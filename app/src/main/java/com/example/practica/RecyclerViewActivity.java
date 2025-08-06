package com.example.practica;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class RecyclerViewActivity extends AppCompatActivity {

    private RecyclerView recycler;
    private InscritosAdapter inscritosAdapter;
    private List<Inscritos> listaIns;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recycler_view);

        listaIns = new ArrayList<>();
        listaIns.add(new Inscritos("9522466", "Esther Gonzales Nina", 15));
        listaIns.add(new Inscritos("2567563", "Damian Sergei Montaño", 18));
        listaIns.add(new Inscritos("6658614", "Jose Negrete Kilo", 13));
        listaIns.add(new Inscritos("6647862", "Maria Osinaga Lilo", 15));
        listaIns.add(new Inscritos("9852670", "Carlos Miranda Choque", 17));
        listaIns.add(new Inscritos("5955216", "Milagros Guillen", 14));

        recycler = findViewById(R.id.recyclervista);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        inscritosAdapter = new InscritosAdapter(listaIns);
        recycler.setAdapter(inscritosAdapter);
    }
}