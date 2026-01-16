package util;

public class InsertionSort {
    public static void sort(Integer[] vetor, int size) {
        for (int i = 1; i < size; i++) {
            int key = vetor[i];
            int j = i - 1;

            while (j >= 0 && vetor[j] > key) {
                vetor[j + 1] = vetor[j];
                j--;
            }
            vetor[j + 1] = key;
        }

    }
}