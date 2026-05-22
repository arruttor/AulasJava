/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package entities;

/**
 *
 * @author Vtorg
 */
public class ListaEncadeada<T> implements Lista<T>{
    private No<T> primeiro;
    private No<T> ultimo;
    private int tamanho;



    public ListaEncadeada(){
        this.primeiro = null;
        this.ultimo = null;
        this.tamanho = 0;
    }

    @Override
    public void inserir(T elemento) {
        No<T> novo = new No<>(elemento);

        if (this.primeiro == null) {
            this.primeiro = novo;
            this.ultimo = this.primeiro;
            this.tamanho ++;
            return;
        }
        No<T> aux = this.ultimo;
        aux.setProximo(novo);
        this.ultimo = novo;
        this.tamanho++;



    }

    @Override
    public T getPrimeiro() {
        if (this.primeiro == null){
            return null;
        }

        return this.primeiro.getElemento();
    }

    @Override
    public T getUltimo() {
        if (this.ultimo == null){
            return null;
        }

        return this.ultimo.getElemento();
    }

    @Override
    public void imprimirLista() {
        if (tamanho == 0){
            System.out.println("lista vazia");
            return;
        }
        No<T> aux = this.primeiro;
        for (int i = 0; i < this.tamanho; i++) {
            System.out.println(aux.getElemento());
            aux = aux.getProximo();
        }

        
    }

    @Override
    public T removerelemento(int posicao) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    @Override
    public T obterElemento(int posicao) {
        throw new UnsupportedOperationException("Not supported yet.");
    }




}
