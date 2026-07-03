package com.example;

import com.example.Entity.Arquivo;
import com.example.Entity.Lista;
import com.example.Entity.Principal;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        Principal tabela = new Principal();
        tabela.gerarTabela();
        Lista lista = new Lista();
        lista.gerarNumerosseq(100);
/*
        System.out.println("Lista ordenada ");
        lista.merge1();
        lista.MergeSort2();
        lista.QuickPivo();
        lista.QuickSp();
        lista.exibir();

        lista.insertionSort();
        lista.selecaoDireta();
        lista.insertionSort();
        lista.bucketSort();
        lista.heap();
        lista.shakeSort();
        lista.ShellSort();
        lista.bucketSort();
        lista.radixSort();
        lista.GnomeSort();
        lista.CombSort();
        lista.exibir();
        lista.TimSort();
        lista.exibir();
        lista.QuickPivo();
        lista.exibir();



        Arquivo arquivorand = new Arquivo("ArqRandom");
        arquivorand.geraArquivoRandomico(8);
        arquivorand.geraArquivoReverso(150);
        arquivorand.geraArquivoTeste();
        arquivorand.Exibe();

        arquivorand.Exibe();
        arquivorand.insertionSort();
        arquivorand.BubbleSort();
        arquivorand.insercaobinaria();
        arquivorand.selectionsort();
        arquivorand.shakeSort();
        arquivorand.heapSort();
        arquivorand.shellSort();
        arquivorand.GnomeSort();
        arquivorand.CombSort();
        arquivorand.BucketSort();
        arquivorand.CoutingSort();
        arquivorand.RadixSort();
        arquivorand.QuickPivo();
        arquivorand.TimSort();
        arquivorand.shellSort();
        arquivorand.MergeSort2();
        arquivorand.QuickPivo();
        arquivorand.QuickSemP();
        arquivorand.Merge1();
        arquivorand.QuickPivo();
        System.out.println("lista ordenada");
        arquivorand.Exibe();
        arquivorand.ExcluirArq();
*/
    }
}