public class Nodo {
    int[] claves;
    int numClaves;
    Nodo[] hijos;
    boolean esHoja;

    Nodo(int t, boolean esHoja) {
        this.esHoja = esHoja;
        this.claves = new int[2 * t - 1];
        this.hijos = new Nodo[2 * t];
        this.numClaves = 0;
    }
}