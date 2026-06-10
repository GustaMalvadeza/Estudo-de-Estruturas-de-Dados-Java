/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lista08vetores;

import java.util.Arrays;

public class questao3 {
    public static void main(String[] args) {
        int[] vetor = Preencher(100000);
        System.out.println(Arrays.toString(vetor));
        Arrays.sort(vetor);
        // bubbleSort(vetor);
        System.out.println(Arrays.toString(vetor));
        
    }
    public static int[] Preencher(int n) {
        int[] vetor = new int[n];
        for (int i=0; i<vetor.length; i++){
            vetor[i] = (int) (Math.random() * 10);
        }
        return vetor;
        
    }
    // Entender isso aqui
    public static void bubbleSort(int[] v) {
        int n = v.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (v[j] > v[j + 1]) {
                    int temp = v[j];
                    v[j] = v[j + 1];
                    v[j + 1] = temp;
                }
            }
        }
    }
}
