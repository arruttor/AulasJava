/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

package entities;

/**
 *
 * @author Vtorg
 */
public interface Lista<T> {    
    void inserir(T elemento);
    T getPrimeiro();
    T getUltimo();
    void imprimirLista();
    T removerelemento(int posicao);
    T obterElemento(int posicao);
}
