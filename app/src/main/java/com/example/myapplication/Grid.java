package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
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

import com.example.myapplication.adapter.Adapter;
import com.example.myapplication.model.Piloto;
import com.example.myapplication.model.RecyclerItemClickListener;

import java.util.ArrayList;

public class Grid extends AppCompatActivity {

    ArrayList<Piloto> pilotos = new ArrayList<>();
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

    Adapter adapter = new Adapter(pilotos);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_grid);

        // configurar recicler view
        lista = findViewById(R.id.Lista);

        criarLista();

        com.example.myapplication.adapter.Adapter adapter = new Adapter(pilotos);

        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
        lista.setHasFixedSize(true);
        lista.setLayoutManager(layoutManager);
        lista.setAdapter(adapter);


        // evento de click
        lista.addOnItemTouchListener(
            new RecyclerItemClickListener(
                    getApplicationContext(),
                    lista,
                    new RecyclerItemClickListener.OnItemClickListener() {
                        @Override
                        public void onItemClick(View view, int position) {
                            if (position == 7){
                                toKimi(view);
                            } else if (position == 5) {
                                toPiastri(view);
                            } else if (position == 6) {
                                toRuss(view);
                            }
                        }

                        @Override
                        public void onLongItemClick(View view, int position) {
                            Toast.makeText(
                                    getApplicationContext(),
                                    pilotos.get(position).getNome(),
                                    Toast.LENGTH_SHORT
                            ).show();
                        }

                        @Override
                        public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {

                        }
                    }
            )
        );


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }

    public void toKimi(View view){
        Intent intent = new Intent(this, Kimi.class);
        startActivity(intent);
    }

    public void toPiastri(View view){
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
    }
    public void toRuss(View view){
        Intent intent = new Intent(this, Russ.class);
        startActivity(intent);
    }

    public void toMenu(View view){
        finish();
    }

    public void criarLista(){
        pilotos.add(new Piloto("Max Verstappen", "Red Bull", "1997"));
        pilotos.add(new Piloto("Sergio Perez", "Red Bull", "1990"));

        pilotos.add(new Piloto("Charles Leclerc", "Ferrari", "1997"));
        pilotos.add(new Piloto("Lewis Hamilton", "Ferrari", "1985"));

        pilotos.add(new Piloto("Lando Norris", "McLaren", "1999"));
        pilotos.add(new Piloto("Oscar Piastri", "McLaren", "2001",R.drawable.img1));

        pilotos.add(new Piloto("George Russell", "Mercedes", "1998",R.drawable.rus1));
        pilotos.add(new Piloto("Kimi Antonelli", "Mercedes", "2006",R.drawable.kimi1));

        pilotos.add(new Piloto("Fernando Alonso", "Aston Martin", "1981"));
        pilotos.add(new Piloto("Lance Stroll", "Aston Martin", "1998"));

        pilotos.add(new Piloto("Pierre Gasly", "Alpine", "1996"));
        pilotos.add(new Piloto("Esteban Ocon", "Alpine", "1996"));

        pilotos.add(new Piloto("Alexander Albon", "Williams", "1996"));
        pilotos.add(new Piloto("Logan Sargeant", "Williams", "2000"));

        pilotos.add(new Piloto("Valtteri Bottas", "Sauber", "1989"));
        pilotos.add(new Piloto("Zhou Guanyu", "Sauber", "1999"));

        pilotos.add(new Piloto("Yuki Tsunoda", "RB", "2000"));
        pilotos.add(new Piloto("Daniel Ricciardo", "RB", "1989"));

        pilotos.add(new Piloto("Kevin Magnussen", "Haas", "1992"));
        pilotos.add(new Piloto("Nico Hulkenberg", "Haas", "1987"));


    }


}