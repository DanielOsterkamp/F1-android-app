package com.example.myapplication;



import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Kimi extends AppCompatActivity {

    int[] imagens = {
            R.drawable.kimi1,
            R.drawable.kimi2
    };


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_kimi);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    int count = 0;
    public void alterarimagem(View view){

        ImageView imagem = findViewById(R.id.imageView2);

        count++;

        if (count >= imagens.length){
            count = 0;
        }

        imagem.setImageResource(imagens[count]);
    }

    public void toMenu(View view){
        Intent intent = new Intent(this, menu.class);
        startActivity(intent);
    }
}