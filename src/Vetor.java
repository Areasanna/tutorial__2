import util.BubbleSort;
import util.InsertionSort;
import util.SelectionSort;
import util.SortType;

public class Vetor {
    private final Integer[] elementos;
    private int tamanho;

    public Vetor(int capacidade) {
        this.elementos = new Integer[capacidade];
        this.tamanho = 0;
    }

    public boolean adiciona(Integer elemento) {
        if (this.tamanho < this.elementos.length) {
            this.elementos[this.tamanho] = elemento;
            this.tamanho++;
            return true;
        } else {
            return false;
        }
    }

    public int tamanho() {
        return this.tamanho;
    }

    public Integer busca(int i) {
        if (!(i >= 0 && i < tamanho)) {
            throw new IllegalArgumentException("Posição inválida.");
        }
        return this.elementos[i];
    }

    public int encontraPosicao(Integer elemento) {
        for (int i = 0; i < this.tamanho; i++) {
            if (this.elementos[i].equals(elemento)) {
                return i;
            }
        }
        return -1;
    }

    public void remove(int posicao) {
        if (!(posicao >= 0 && posicao < tamanho)) {
            throw new IllegalArgumentException("Posição inválida");
        }
        for (int i = posicao; i < this.tamanho - 1; i++) {
            this.elementos[i] = this.elementos[i + 1];
        }
        this.tamanho--;
        this.elementos[tamanho] = null;
    }
    // Método adiciona(int posicao, Integer elemento) não implementado corretamente
    public boolean adiciona(int posicao, Integer elemento) {
        if (posicao < 0 || posicao >= this.elementos.length) {
            throw new IllegalArgumentException("Posição inválida para sobrescrita.");
        }
        this.elementos[posicao] = elemento;
        // Nota: Se você adicionar em uma posição vaga, precisaria atualizar o 'tamanho'
        return true;
    }

    public void ordena(SortType sortType) {
        switch (sortType) {
            case BUBBLE:
                BubbleSort.sort(elementos, tamanho);
                break;
            case INSERTION:
                InsertionSort.sort(elementos, tamanho);
                break;
            case SELECTION:
                SelectionSort.sort(elementos, tamanho);
                break;
            default:
                throw new IllegalArgumentException("Tipo de ordenação inválido!");
        }
    }

    public int pesquisaBinaria(int numeroProcurado){
        int inicio = 0;
        int fim = tamanho -1;

        while(inicio <= fim){
            int media = (inicio + fim) / 2;

            if (this.elementos[media] == numeroProcurado) {
                return media;
            } else if (this.elementos[media] < numeroProcurado) {
                inicio = media + 1;
            } else {
                fim = media - 1;
            }
        }
        return -1;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Vetor {\n");
        sb.append("\titems: [");
        for (int i = 0; i < tamanho; i++) {
            sb.append(elementos[i]);
            if (i < tamanho - 1) {
                sb.append(", ");
            }
        }
        sb.append("]\n");
        sb.append(String.format("\tcapacity: %d\n", elementos.length));
        sb.append(String.format("\tsize: %d\n", tamanho));
        sb.append("}");
        return sb.toString();
    }
}