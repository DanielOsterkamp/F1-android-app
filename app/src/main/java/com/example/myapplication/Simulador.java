package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Simulador extends AppCompatActivity {

    TextView label;
    ProgressBar barra;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_simulador);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        label = findViewById(R.id.textView2);
        barra = findViewById(R.id.progressBar);
    }


    int velocidade = 0;
    public void toMenu(View view){
        Intent intent = new Intent(this, menu.class);
        startActivity(intent);
    }
    public void acelerar(View view){
        if (velocidade < 370)
            velocidade = velocidade + 10;
        String texto = String.valueOf(velocidade) + "km/h";
        label.setText(texto);
        barra.setProgress(velocidade);
    }
    public void freiar(View view){
        if (velocidade >= 10)
            velocidade = velocidade - 10;
        String texto = String.valueOf(velocidade) + "km/h";
        label.setText(texto);
        barra.setProgress(velocidade);
    }
}