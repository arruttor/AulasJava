/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package entities;

/**
 *
 * @author Vtorg
 */
public class No<T> {

        private T elemento;
        private No<T> proximo;

        public No(T elemento){
            this.elemento = elemento;
            this.proximo = null;
        }

        public T getElemento(){
            return this.elemento;
        }

        public void setProximo(No<T> proximo){
            this.proximo = proximo;
        }

        public No<T> getProximo(){
            return this.proximo;
        }

}
