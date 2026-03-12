package com.example.myapplication;



import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Russ extends AppCompatActivity {

    MediaPlayer musica;
    int[] imagens = {
            R.drawable.rus1,
            R.drawable.rus2,
            R.drawable.rus3,
            R.drawable.rus4,
            R.drawable.rus5,
            R.drawable.rus6
    };


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_russ);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });



        musica = MediaPlayer.create(this, R.raw.arab);
        musica.setLooping(true); // repetir música
        musica.start();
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

    @Override
    protected void onPause() {
        super.onPause();

        if (musica != null) {
            musica.pause();
        }
    }

}