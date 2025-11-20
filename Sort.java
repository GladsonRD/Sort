/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package teste1.sort;

import java.util.Random;

public class Sort {

    // ---------- BUBBLE SORT ----------
    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        boolean trocou;
        for (int i = 0; i < n - 1; i++) {
            trocou = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    trocou = true;
                }
            }
            if (!trocou) break;
        }
    }

    // ---------- SELECTION SORT ----------
    public static void selectionSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[min]) {
                    min = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
    }

    // ---------- INSERTION SORT ----------
    public static void insertionSort(int[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            int chave = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > chave) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = chave;
        }
    }
    
    // ---------- MERGE SORT ----------
    public static void mergeSort(int[] arr, int inicio, int fim) {
        if (inicio < fim) {
            int meio = (inicio + fim) / 2;
            mergeSort(arr, inicio, meio);
            mergeSort(arr, meio + 1, fim);
            merge(arr, inicio, meio, fim);
        }
    }

    private static void merge(int[] arr, int inicio, int meio, int fim) {
        int n1 = meio - inicio + 1;
        int n2 = fim - meio;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++)
            L[i] = arr[inicio + i];
        for (int j = 0; j < n2; j++)
            R[j] = arr[meio + 1 + j];

        int i = 0, j = 0, k = inicio;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    // ---------- PROGRAMA PRINCIPAL ----------
    public static void main(String[] args) {
        int tamanho = 10; // pode mudar para 100, 1000, 5000
        Random random = new Random();
        int[] base = new int[tamanho];

        // Gera vetor aleatório
        for (int i = 0; i < tamanho; i++) {
            base[i] = random.nextInt(100); // 0 a 99
        }

        // Mostra o vetor original
        System.out.println("Vetor original:");
        for (int num : base) {
            System.out.print(num + " ");
        }

        // Faz cópias do mesmo vetor
        int[] v1 = base.clone();
        int[] v2 = base.clone();
        int[] v3 = base.clone();
        int[] v4 = base.clone();

        System.out.println("\n\n--- Comparando Algoritmos ---");

        // ---------- Bubble Sort ----------
        long inicio = System.nanoTime();
        bubbleSort(v1);
        long fim = System.nanoTime();
        long tempoBubble = fim - inicio;

        // ---------- Selection Sort ----------
        inicio = System.nanoTime();
        selectionSort(v2);
        fim = System.nanoTime();
        long tempoSelection = fim - inicio;

        // ---------- Insertion Sort ----------
        inicio = System.nanoTime();
        insertionSort(v3);
        fim = System.nanoTime();
        long tempoInsertion = fim - inicio;
        
        // ---------- Merge Sort ----------
        inicio = System.nanoTime();
        mergeSort(v4, 0, v4.length - 1);
        fim = System.nanoTime();
        long tempoMerge = fim - inicio;

        // ---------- Exibe resultados ----------
        System.out.println("\nVetor ordenado (Bubble Sort):");
        for (int num : v1) {
            System.out.print(num + " ");
        }
        
        System.out.println("\n\nVetor ordenado (Selection Sort):");
        for (int num : v2) {
            System.out.print(num + " ");
        }
        
        System.out.println("\n\nVetor ordenado (Insertion Sort):");
        for (int num : v3) {
            System.out.print(num + " ");
        }
        
        System.out.println("\n\nVetor ordenado (Marge Sort):");
        for (int num : v4) {
            System.out.print(num + " ");
        }

        System.out.println("\n\nTempos de execução:");
        System.out.println("Bubble Sort:    " + tempoBubble + " ns");
        System.out.println("Selection Sort: " + tempoSelection + " ns");
        System.out.println("Insertion Sort: " + tempoInsertion + " ns");
        System.out.println("Merge Sort:     " + tempoMerge + " ns");
    }
}

