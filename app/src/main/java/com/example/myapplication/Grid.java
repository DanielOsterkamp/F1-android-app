package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class Grid extends AppCompatActivity {

    String[] pilotosF1_2026 = {
            "Lando Norris",
            "Oscar Piastri",
            "George Russell",
            "Andrea Kimi Antonelli",
            "Max Verstappen",
            "Isack Hadjar",
            "Charles Leclerc",
            "Lewis Hamilton",
            "Carlos Sainz",
            "Alexander Albon",
            "Liam Lawson",
            "Arvid Lindblad",
            "Fernando Alonso",
            "Lance Stroll",
            "Esteban Ocon",
            "Oliver Bearman",
            "Nico Hulkenberg",
            "Gabriel Bortoleto",
            "Pierre Gasly",
            "Franco Colapinto",
            "Sergio Perez",
            "Valtteri Bottas"
    };

    public RecyclerView lista;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_grid);

        lista = findViewById(R.id.Lista);

        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
        lista.setHasFixedSize(true);
        lista.setLayoutManager(layoutManager);



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }


}