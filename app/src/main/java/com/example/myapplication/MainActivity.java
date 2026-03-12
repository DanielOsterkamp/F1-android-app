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

public class MainActivity extends AppCompatActivity {

    MediaPlayer musica;
    int[] imagens = {
            R.drawable.img1,
            R.drawable.img2,
            R.drawable.img3,
            R.drawable.img4,
            R.drawable.img5,
            R.drawable.img6,
            R.drawable.img7,
            R.drawable.img8
    };


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);



        musica = MediaPlayer.create(this, R.raw.manatwork);
        musica.setLooping(true); // repetir música
        musica.start();

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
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

    @Override
    protected void onPause() {
        super.onPause();

        if (musica != null) {
            musica.pause();
        }
    }

}