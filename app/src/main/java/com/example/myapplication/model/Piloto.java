package com.example.myapplication.model;

public class Piloto {
   private String nome;
    private String equipe;
    private String ano;

    private int imagem;

    public Piloto(String nome, String equipe, String ano){
        this.nome = nome;
        this.equipe = equipe;
        this.ano = ano;
    }

    public Piloto(String nome, String equipe, String ano, int imagem){
        this.nome = nome;
        this.equipe = equipe;
        this.ano = ano;
        this.imagem = imagem;
    }

    public int getImagem() {
        return imagem;
    }

    public void setImagem(int imagem) {
        this.imagem = imagem;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEquipe() {
        return equipe;
    }

    public void setEquipe(String equipe) {
        this.equipe = equipe;
    }

    public String getAno() {
        return ano;
    }

    public void setAno(String ano) {
        this.ano = ano;
    }


}
