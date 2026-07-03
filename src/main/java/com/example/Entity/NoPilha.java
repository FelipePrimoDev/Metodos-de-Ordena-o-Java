package com.example.Entity;

public class NoPilha {
    // atributos
    private int inicio,fim;
    private NoPilha prox;

    public NoPilha(int inicio, int fim, NoPilha prox) {
        this.inicio = inicio;
        this.fim = fim;
        this.prox = prox;
    }

    public int getInicio() {
        return inicio;
    }

    public void setInicio(int inicio) {
        this.inicio = inicio;
    }

    public int getFim() {
        return fim;
    }

    public void setFim(int fim) {
        this.fim = fim;
    }

    public NoPilha getProx() {
        return prox;
    }

    public void setProx(NoPilha prox) {
        this.prox = prox;
    }
}
