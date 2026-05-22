package com.gustavolucasdev.entities;

public class Estudantes {
    private String nome;
    private String email;
    private int quartoEscolhido;

    public Estudantes (String nome, String email, int quartoEscolhido){
        this.nome = nome;
        this.email = email;
        this.quartoEscolhido = quartoEscolhido;
    }

    public String getNome() {
        return nome;
    }

    public void setName(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getQuartoEscolhido() {
        return quartoEscolhido;
    }

    public void setQuartoEscolhido(int quartoEscolhido) {
        this.quartoEscolhido = quartoEscolhido;
    }
}
