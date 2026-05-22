public class Noa <T> {

    private final T elemento;
    private Noa<T> proximo;
    private Noa<T> anterior;

    public Noa(T elemento) {
        this.elemento = elemento;
        this.proximo = null;
        this.anterior = null;
    }

    public T getElemento() {
        return this.elemento;
    }

    public Noa<T> getProximo() {
        return proximo;
    }

    public void setProximo(Noa<T> proximo) {
        this.proximo = proximo;
    }

    public Noa<T> getAnterior() {
        return this.anterior;
    }

    public void setAnterior(Noa<T> anterior) {
        this.anterior = anterior;
    }
}
