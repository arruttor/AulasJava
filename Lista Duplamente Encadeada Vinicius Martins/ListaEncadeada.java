public class ListaEncadeada<T> implements Lista<T> {

    private No<T> primeiro;
    private No<T> ultimo;
    private int tamanho;

    public ListaEncadeada() {
        this.primeiro = null;
        this.ultimo = null;
        this.tamanho = 0;
    }

    @Override
    public T getPrimeiro() {
        if (this.primeiro == null) {
            return null;
        }
        return this.primeiro.getElemento();
    }

    @Override
    public T getUltimo() {
        if (this.ultimo == null) {
            return null;
        }
        return this.ultimo.getElemento();
    }

    @Override
    public int getTamanho() {
        return this.tamanho;
    }

    @Override
    public boolean estaVazia() {
        return this.tamanho == 0;
    }

    @Override
    public void inserir(T elemento) {
        No<T> oi = new No<>(elemento);

        if (estaVazia()) {
            this.primeiro = oi;
            this.ultimo = oi;

            System.out.println("Primeiro item da lista inserido");
        } else {
            this.ultimo.setProximo(oi);
            oi.setAnterior(this.ultimo);
            this.ultimo = oi;
            System.out.println("Item inserido no final da lista");

        }

        tamanho++;

    }

    public void inserir(T elemento, int posicao) {
        No<T> oi = new No<>(elemento);
        No<T> aux = primeiro;
        int recursivo = 0;

        if (posicao < 0) {
            System.out.println("A posicao não pode ser menor que 0");
            return;
        }
        if (estaVazia() && posicao == 0) {
            this.primeiro = oi;
            this.ultimo = oi;
            System.out.println("Primeiro item da lista inserido");
        } else if (posicao >= tamanho) {
            this.ultimo.setProximo(oi);
            oi.setAnterior(this.ultimo);
            this.ultimo = oi;
            System.out.println("item inserido no final da Lista");
        }

        else {
            while (recursivo != posicao) {
                aux = aux.getProximo();
                recursivo++;
            }
            No<T> anterior = aux.getAnterior();
            if (anterior != null) {
                anterior.setProximo(oi);
                oi.setAnterior(anterior);
            } else {
                this.primeiro = oi;
            }
            oi.setProximo(aux);
            aux.setAnterior(oi);

            System.out.println("Item inserido na posição " + posicao);
        }

        tamanho++;

    }

    @Override
    public T remover(int posicao) {
        int recursivo = 0;
        No<T> aux = primeiro;
        if (estaVazia()) {
            System.out.println("A lista já está vazia");
            return null;
        }
        if (posicao <0 || posicao >= tamanho) {
            System.out.println("posicao não existe na fila");
            return null;
        }
        while (recursivo != posicao) {
            aux = aux.getProximo();
            recursivo++;
        }
        if (tamanho == 1){
            this.ultimo = null;
            this.primeiro = null;
            tamanho--;
            System.out.println("item excluido da lista");
            return aux.getElemento();
        }
        
        No<T> anterior = aux.getAnterior();
        No<T> proximo = aux.getProximo();
        
        if (anterior == null) {
            proximo.setAnterior(null);
            this.primeiro = proximo;
        } else if (proximo == null) {
            anterior.setProximo(null);
            this.ultimo = anterior;
        } else {
            anterior.setProximo(proximo);
            proximo.setAnterior(anterior);
        }

        tamanho--;
        System.out.println("item excluido da lista");
        return aux.getElemento();
    }


    public T obter(int posicao){
        if(estaVazia()){
            System.out.println("A lista está vazia");
            return null;
        }

        if(posicao < 0 || posicao >= tamanho){
            System.out.println("posicao não encontrada na lista");
            return null;
        }        
        No<T> aux = primeiro;

        for(int i = 0; i< posicao; i++){
            aux = aux.getProximo();
        }

        return aux.getElemento();
    }

    public boolean contem(T elemento){
        No<T> aux = primeiro;

        for(int i = 0; i< tamanho; i++){
            if (aux.getElemento() != null && aux.getElemento().equals(elemento)){
                return true;
            }
            aux = aux.getProximo();
        }
        return false;
    }

    public void imprimir(){
        No<T> aux = primeiro;
        System.out.println("Lista:");
        System.out.println("==========================");
        for(int i = 0; i <= tamanho; i++){
            System.out.println("[ " + aux.getElemento() + " ]");
        }
        System.out.println("==========================");        
    }

    public void esvaziar(){
        this.ultimo = null;
        this.primeiro = null;
        tamanho = 0;
    }
}
