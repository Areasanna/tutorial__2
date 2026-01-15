import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Vetor lista = new Vetor(5);

        lista.adiciona(10);
        lista.adiciona(20);
        lista.adiciona(30);
        lista.adiciona(35);
        lista.adiciona(45);

        // System.out.println(lista);
        // System.out.println("Tamanho atual: " + lista.tamanho());
        //  System.out.println("Item na posição 0: " + lista.buscar(0));
        // System.out.println("Posição do Elemento 20: " + lista.busca(20));
        // System.out.println("Posição do Elemento 99: " + lista.busca(99));

        lista.remove(0);
        System.out.println(lista);

        lista.adiciona(0,1);
        System.out.println(lista);

        Vetor.SortType algoritmo;
        if(lista.tamanho()< 10){
            algoritmo = Vetor.SortType.INSERTION;
        }else if (lista.tamanho() < 50){
            algoritmo = Vetor.SortType.SELECTION;
        }else {
            algoritmo = Vetor.SortType.BUBBLE;
        }
        System.out.println("Usando: "+ algoritmo);
        lista.sort(algoritmo);
        System.out.println("Resusltado: "+lista);

        Integer[] listas = {25,42,7,8,9,5,4,23,12};
        System.out.println("Antes: "+ Arrays.toString(listas));

        //BubbleSort.sort(listas, listas.length);
        InsertionSort.sort(listas, listas.length);
        //SelectionSort.sort(listas, listas.length);
        System.out.println("Depois: " + Arrays.toString(listas));

        int numeroEncontrado = 45;
        System.out.println("\nBuscando o número: " + numeroEncontrado);
        int posicao = lista.pesquisaBinaria(numeroEncontrado);
        if (posicao != -1) {
            System.out.println("Encontrado: Elemento " + numeroEncontrado + " encontrado no índice " + posicao);
        } else {
            System.out.println("Erro: Elemento " + numeroEncontrado + " não encontrado no vetor.");
        }



    }
}