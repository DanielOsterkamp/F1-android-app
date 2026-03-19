package com.example.myapplication.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myapplication.R;
import com.example.myapplication.model.Piloto;

import java.util.List;

public class Adapter extends RecyclerView.Adapter<Adapter.MyViewHolder> {

    private List<Piloto> listaPiloto;
    public Adapter(List<Piloto> lista) {
        this.listaPiloto = lista;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemLista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.adapterlista, parent, false);
        return new MyViewHolder(itemLista);
    }

    @Override
    public void onBindViewHolder(@NonNull MyViewHolder holder, int position) {
        Piloto piloto = listaPiloto.get(position);
        holder.Nome.setText(piloto.getNome());
        holder.Equipe.setText(piloto.getEquipe());
        holder.Ano.setText(piloto.getAno());
        holder.imagem.setImageResource(piloto.getImagem());
    }

    @Override
    public int getItemCount() {
        return listaPiloto.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {

        TextView Nome;
        TextView Equipe;
        TextView Ano;

        ImageView imagem;
        public MyViewHolder(View itemView){
            super(itemView);

            Nome = itemView.findViewById(R.id.textView7);
            Equipe = itemView.findViewById(R.id.textView12);
            Ano = itemView.findViewById(R.id.textView8);
            imagem = itemView.findViewById(R.id.imageView3);
        }
    }
}
