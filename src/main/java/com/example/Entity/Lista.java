package com.example.Entity;

public class Lista {
    private noLista inicio;
    private noLista Final;
    private int tl;

    public Lista(){
        inicio = Final = null;
        tl = 0;
    }
    public noLista getInicio(){
        return inicio;
    }
    public noLista getFinal(){return Final;}


    public int getTl(){
        return tl;
    }

    public void gerarNumerosseq(int num){
        for (int i = num; i >0; i--) {
            inserirNaLista(i);
        }

    }
    public void inserirNaLista(int elem){
        noLista nolista = new noLista(elem, null,null);
        if(inicio==null){
            inicio = nolista;
            Final = nolista;
        }
        else{

            noLista aux = inicio;
            while(aux.getProximo()!=null)
                aux = aux.getProximo();
            aux.setProximo(nolista);
            nolista.setAntetior(aux);
            Final = nolista;
        }
        tl++;
    }
    public void inserirnaLista(noLista no){
        if(inicio==null){
            inicio = no;
        }
        else{
            noLista aux = inicio;
            while(aux.getProximo()!=null)
                aux = aux.getProximo();
            aux.setProximo(no);
            no.setAntetior(aux);
        }
        tl++;
    }
    /* Codigo da selecao direta coloca o i no inicio da lista
    * e ele varre a lista toda para encontrando o menor elemento
    * grava na posição i o menor elemento e muda o valor que estava em i para a posição que
    * o menor elemento foi encontrado
    * a posicao do i vai para frente isso significa que o primeiro elemento foi ordenado
    * esse processo vai se repetir ate i ser nulo */
    public void selecaoDireta()
    {
        noLista i = inicio, j ,menor;
        while(i !=null)
        {
            menor = i;
            j = i.getProximo();
            while(j != null)
            {
                if(j.getInfo()<menor.getInfo())
                {
                    menor = j;
                }
                j = j.getProximo();
            }
            int aux = i.getInfo();
            i.setInfo(menor.getInfo());
            menor.setInfo(aux);
            i=i.getProximo();
        }
    }
    public void insertionSort(){
        noLista pos, i;
        int aux;
        i = inicio.getProximo();
        while(i!=null){
            aux = i.getInfo();
            pos = i;
            while(pos!=inicio && aux<pos.getAnterior().getInfo()){
                pos.setInfo(pos.getAnterior().getInfo());
                pos = pos.getAnterior();
            }
            pos.setInfo(aux);
            i = i.getProximo();

        }
    }
    public void blubleSort()
    {
        noLista i = Final,aux;

        while(i.getAnterior()!=null)
        {
            aux= inicio;
            while(aux.getProximo()!=null)
            {
                if(aux.getInfo() > aux.getProximo().getInfo())
                {
                    int temp =  aux.getProximo().getInfo();
                    aux.getProximo().setInfo(aux.getInfo());
                    aux.setInfo(temp);
                }
                aux = aux.getProximo();
            }
            i = i.getAnterior();
        }
    }

    public void shakeSort()
    {
        noLista comeco = inicio, fim = Final;
        int aux ;
        boolean flag = true;
        while(flag && comeco != fim)
        {
            flag = false;
            noLista atual = comeco;
            while(atual != fim)
            {
                if(atual.getInfo() > atual.getProximo().getInfo())
                {
                    aux = atual.getProximo().getInfo();
                    atual.getProximo().setInfo(atual.getInfo());
                    atual.setInfo(aux);
                    flag = true;
                }
                atual = atual.getProximo();
            }
            fim =  fim.getAnterior();
            atual = fim;
            if(flag)
            {
                flag = false;
                while(atual != comeco)
                {
                    if(atual.getInfo() < atual.getAnterior().getInfo())
                    {
                        aux = atual.getInfo();
                        atual.setInfo(atual.getAnterior().getInfo());
                        atual.getAnterior().setInfo(aux);
                        flag = true;
                    }
                    atual = atual.getAnterior();
                }
                comeco = comeco.getProximo();
            }
        }
    }
    public int contaNo()
    {
       noLista aux = inicio;
       int cont = 0;
       while(aux!=null)
       {
           aux = aux.getProximo();
           cont++;
       }
       return cont;
    }
    public noLista posicaoPont(int num)
    {
        noLista temp = inicio;
        int i =0;
        while(i < num)
        {
            temp = temp.getProximo();
            i++;
        }
        return temp;
    }
    public void Merge2(int esq, int dir, Lista aux){
        if(esq<dir){
            int meio = (esq+dir)/2;
            Merge2(esq, meio, aux);
            Merge2(meio+1, dir, aux);
            Fusao_t(esq, meio, meio+1, dir, aux);
        }
    }

    public void MergeSort2(){
        Lista aux = new Lista();
        Merge2(0, tl-1, aux);
    }
    public void heap()
    {
        int tl2 = contaNo(), aux, esq ,dir ,painum;
        noLista pai, fe , fd , posmaior, fim;
        fim = posicaoPont(tl -1);
        while(tl2 > 1)
        {
            painum = tl2/2 -1;
            pai = posicaoPont(painum);
            while(painum >= 0)
            {
                esq = painum*2+1;
                dir = esq+1;
                fe = posicaoPont(esq);
                fd = posicaoPont(dir);
                if(dir < tl2 && fd.getInfo() > fe.getInfo())
                {
                    posmaior = fd;
                }
                else
                {
                    posmaior = fe;
                }
                if(posmaior.getInfo() > pai.getInfo())
                {
                    aux = posmaior.getInfo();
                    posmaior.setInfo(pai.getInfo());
                    pai.setInfo(aux);
                }
                painum--;
                pai = pai.getAnterior();
            }

            aux = fim.getInfo();
            fim.setInfo(inicio.getInfo());
            inicio.setInfo(aux);
            fim = fim.getAnterior();
            tl2--;
        }
    }

    public void ShellSort()
    {
        int dist = tl/2 , aux , k;
        noLista no , distancia;

        while(dist > 0)
        {
            for(int i = 0; i < dist; i++)
            {
                int j=i;
                while(j+dist < tl)
                {
                    no = posicaoPont(j);
                    distancia = posicaoPont(j+dist);
                    if(no.getInfo() > distancia.getInfo())
                    {
                        aux = no.getInfo();
                        no.setInfo(distancia.getInfo());
                        distancia.setInfo(aux);
                        k=j;
                        no =  posicaoPont(k);
                        distancia = posicaoPont(k-dist);
                        while(k-dist > i && no.getInfo() < distancia.getInfo())
                        {
                            aux = no.getInfo();
                            no.setInfo(distancia.getInfo());
                            distancia.setInfo(aux);
                            k=k-dist;
                            no =  posicaoPont(k);
                            distancia = posicaoPont(k-dist);
                        }
                    }
                    j=j+dist;
                }
            }
            dist=dist/2;
        }
    }
    public void QuickSp()
    {
        QuickSemPivoIterativo(0,tl-1);
    }
    public void QuickSemPivoIterativo(int inicio, int fim) {
        Pilha P1 = new Pilha();
        P1.push(inicio, fim);

        while (!P1.isEmpty()) {
            NoPilha intervalo = P1.pop();
            int esq = intervalo.getInicio();
            int dir = intervalo.getFim();

            int i = esq;
            int j = dir;
            boolean movendoDireita = true;

            // Particionamento
            while (i < j) {
                noLista noI = posicaoPont(i);
                noLista noJ = posicaoPont(j);

                if (movendoDireita) {
                    if (noI.getInfo() <= noJ.getInfo()) {
                        i++;
                    } else {
                        // Troca os valores
                        int aux = noI.getInfo();
                        noI.setInfo(noJ.getInfo());
                        noJ.setInfo(aux);
                        movendoDireita = false;
                    }
                } else {
                    if (noJ.getInfo() >= noI.getInfo()) {
                        j--;
                    } else {
                        // Troca os valores
                        int aux = noI.getInfo();
                        noI.setInfo(noJ.getInfo());
                        noJ.setInfo(aux);
                        movendoDireita = true;
                    }
                }
            }
            if (esq < i - 1)
                P1.push(esq, i - 1);
            if (i + 1 < dir)
                P1.push(i + 1, dir);
        }
    }
    // merge 1 implementacao em lista
    public void merge1(){
        int seq = 1;
        while(seq<tl){
            Lista part1 = new Lista(), part2 = new Lista();
            particao(part1, part2,seq);
            fusao(part1,part2,seq);
            seq*=2;
        }
    }
    public void particao(Lista p1, Lista p2, int seq) {
        noLista aux = inicio;

        while (aux != null) {
            for (int i = 0; i < seq && aux != null; i++) {
                p1.inserirNaLista(aux.getInfo());
                aux = aux.getProximo();
            }
            for (int i = 0; i < seq && aux != null; i++) {
                p2.inserirNaLista(aux.getInfo());
                aux = aux.getProximo();
            }
        }
    }
    public void fusao(Lista l1,Lista l2,int seq)
    {
        int k = 0;
        noLista no = inicio;

        while(k<tl)
        {
            int i = 0, j = 0;
            while(i < seq && j < seq && l1.inicio != null && l2.inicio != null)
            {
                if(l1.inicio.getInfo() < l2.inicio.getInfo())
                {
                    no.setInfo(l1.inicio.getInfo());
                    l1.inicio = l1.inicio.getProximo();
                    i++;
                }
                else
                {
                    no.setInfo(l2.inicio.getInfo());
                    l2.inicio = l2.inicio.getProximo();
                    j++;
                }
                no = no.getProximo();
                k++;
            }

            while(i < seq && l1.inicio != null)
            {
                no.setInfo(l1.inicio.getInfo());
                no = no.getProximo();
                l1.inicio = l1.inicio.getProximo();
                i++;
                k++;
            }
            while(j < seq && l2.inicio != null)
            {
                no.setInfo(l2.inicio.getInfo());
                no = no.getProximo();
                l2.inicio = l2.inicio.getProximo();
                j++;
                k++;
            }
        }
    }
    public int EncontrarMaior()
    {
        int maior = 0, i = 0;
        noLista no = inicio;
        while(i < tl)
        {
            if(no.getInfo() < maior)
            {
                maior = no.getInfo();
            }
            i++;
        }
        return maior;
    }
    public void coutingsort(){
        noLista aux = inicio;
        int maior = aux.getInfo();
        while(aux!=null){
            if (aux.getInfo()>maior)
                maior = aux.getInfo();
            aux = aux.getProximo();
        }

        int[] vet = new int[maior+1];
        for (int i = 0; i <=maior; i++) {
            vet[i] = 0;
        }
        aux = inicio;
        while (aux!=null) {
            vet[aux.getInfo()]++;
            aux = aux.getProximo();
        }
        aux = inicio;
        for (int i = 0; i <= maior ; i++) {
            while(vet[i]>0){
                aux.setInfo(i);
                vet[i]--;
                aux= aux.getProximo();
            }
        }
    }
    public void bucketSort(){
        int  max;

        noLista aux = inicio;
        max  = inicio.getInfo();
        while(aux!=null){
            if(aux.getInfo()>max)
                max = aux.getInfo();
            aux = aux.getProximo();
        }

        Lista[] list = new Lista[10];
        aux = inicio;
        int pos;

        while(aux!=null){
            pos = (int)(((double) aux.getInfo()/(max+1)) * 10);

            if(list[pos] == null)
                list[pos] = new Lista();
            list[pos].inserirNaLista(aux.getInfo());
            aux = aux.getProximo();
        }
        inicio = null;
        for (int i = 0; i < list.length; i++) {
            if(list[i]!=null){
                list[i].insertionSort();
                inserirnaLista(list[i].inicio);
            }
        }

    }
    public void Couting_r(int digito) {
        int[] vet = new int[10];

        noLista aux = inicio;
        int tamanho = 0;
        while (aux != null) {
            vet[(aux.getInfo() / digito) % 10]++;
            aux = aux.getProximo();
            tamanho++;
        }
        for (int i = 1; i < 10; i++) {
            vet[i] += vet[i - 1];
        }
        int[] saida = new int[tamanho];
        int[] tempDados = new int[tamanho];
        aux = inicio;
        for (int i = 0; i < tamanho; i++) {
            tempDados[i] = aux.getInfo();
            aux = aux.getProximo();
        }
        for (int i = tamanho - 1; i >= 0; i--) {
            int d = (tempDados[i] / digito) % 10;
            saida[vet[d] - 1] = tempDados[i];
            vet[d]--;
        }
        aux = inicio;
        for (int i = 0; i < tamanho; i++) {
            aux.setInfo(saida[i]);
            aux = aux.getProximo();
        }
    }
    public void radixSort(){
        noLista aux= inicio.getProximo();
        int maior = inicio.getInfo();
        while (aux!=null){
            if(aux.getInfo()>maior)
                maior = aux.getInfo();
            aux = aux.getProximo();
        }

        int digito =1;
        while(maior/digito>0){
            Couting_r(digito);
            digito *=10;
        }

    }
    public void CombSort(){

        int range =(int)(tl/1.3);
        noLista auxi = inicio;
        noLista auxj;
        int temp;
        boolean flag = true;
        while(range>1 || flag){
            auxi =inicio;
            auxj =posicaoPont(range);
            flag = false;
            while(auxj!=null){
                if(auxj.getInfo()< auxi.getInfo()){
                    temp = auxj.getInfo();
                    auxj.setInfo(auxi.getInfo());
                    auxi.setInfo(temp);
                    flag = true;
                }
                auxj = auxj.getProximo();
                auxi = auxi.getProximo();
            }
            range/=1.3;
        }
    }
    public void GnomeSort(){
        noLista aux = inicio;
        int temp;
        while(aux!=null){
            if(aux == inicio)
                aux = aux.getProximo();
            if(aux.getInfo()>=aux.getAnterior().getInfo())
                aux = aux.getProximo();
            else{
                temp = aux.getInfo();
                aux.setInfo(aux.getAnterior().getInfo());
                aux.getAnterior().setInfo(temp);
                aux = aux.getAnterior();
            }

        }

    }
    public void Fusao_t(int ini1, int fim1, int ini2, int fim2, Lista aux){
        noLista regi, regj;
        int k;
        int i = ini1, j=ini2;
        regi = posicaoPont(ini1);
        regj = posicaoPont(ini2);
        while(ini1<=fim1 && ini2<=fim2){
            if(regi.getInfo()<regj.getInfo()){
                aux.inserirNaLista(regi.getInfo());
                regi= regi.getProximo();
                ini1++;
            }else{
                aux.inserirNaLista(regj.getInfo());
                regj= regj.getProximo();
                ini2++;
            }
        }
        while(ini1<=fim1){
            aux.inserirNaLista(regi.getInfo());
            regi= regi.getProximo();
            ini1++;
        }
        while(ini2<=fim2){
            aux.inserirNaLista(regj.getInfo());
            regj= regj.getProximo();
            ini2++;
        }
        regi = posicaoPont(i);
        while(aux.inicio!=null){
            regi.setInfo(aux.inicio.getInfo());
            aux.inicio = aux.inicio.getProximo();
            regi = regi.getProximo();
        }

    }
    public void TimSort(){
        int runs = 4;
        noLista regi, regj, aux;
        int temp;

        regi= inicio.getProximo();
        while(regi!=null){
            int i = 1;
            aux = regi.getAnterior();
            while(regi!=null && i<runs){
                regj = regi;
                temp= regj.getInfo();
                while(regj!=aux && temp<regj.getAnterior().getInfo()){
                    regj.setInfo(regj.getAnterior().getInfo());
                    regj = regj.getAnterior();
                }

                regj.setInfo(temp);
                regi = regi.getProximo();
                i++;
            }
            if(regi!=null)
                regi = regi.getProximo();
        }


        int ini1, fim1, ini2, fim2;
        Lista auxx = new Lista();
        while(runs<tl){
            ini1=0;
            while(ini1<tl){
                fim1 = ini1+runs-1;
                if(fim1<tl){
                    ini2= fim1+1;
                    fim2=ini2+runs-1;
                    if(fim2>=tl){
                        fim2=tl-1;
                    }
                    Fusao_t(ini1,fim1,ini2,fim2, auxx);
                }

                ini1+=runs*2;
            }

            runs*=2;
        }
    }
    private void QuickP(int ini, int fim){
        int i = ini, j = fim, aux;
        noLista regi, regj;
        int valorpivo = posicaoPont((ini+fim)/2).getInfo();
        regi = posicaoPont(i);
        regj = posicaoPont(j);
        while(i<=j){

            while(regi.getInfo()<valorpivo){
                regi = regi.getProximo();
                i++;
            }


            while(regj.getInfo()> valorpivo){
                regj = regj.getAnterior();
                j--;
            }

            if(i<=j){
                aux = regi.getInfo();
                regi.setInfo(regj.getInfo());
                regj.setInfo(aux);
                if (regi.getProximo() != null)
                    regi = regi.getProximo();
                if (regj.getAnterior() != null)
                    regj = regj.getAnterior();

                i++;
                j--;
            }
        }

        if(ini<j)
            QuickP(ini,j);
        if(i<fim)
            QuickP(i,fim);
    }

    public void QuickPivo(){
        QuickP(0, tl-1);
    }
    public void exibirInverso(){
        noLista aux = Final;
        while(aux!=null){
            System.out.println(aux.getInfo());
            aux = aux.getAnterior();
        }
    }
    public void exibir(){
        noLista i = inicio;
        while(i!=null){
            System.out.println(i.getInfo());
            i=i.getProximo();
        }
    }























}
