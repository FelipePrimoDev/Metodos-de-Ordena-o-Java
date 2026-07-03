package com.example.Entity;

public class Pilha {

    private NoPilha topo;

    public Pilha() {
        topo = null;
    }

    public boolean isEmpty(){
        return topo == null;
    }
    public void push(int inicio,int fim) {
        NoPilha novo = new NoPilha(inicio,fim,topo);
        topo = novo;
    }
    public NoPilha pop() {
        if(isEmpty())
        {
            return null;
        }
         NoPilha aux = topo;
         topo = topo.getProx();
         return aux;
    }
}
