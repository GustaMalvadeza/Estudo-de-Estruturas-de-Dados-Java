/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lista09vetores;

import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author g8072
 */
public class questao2 {
    public static void main(String[] args) {
        int[] nbs= new int[50];
        preencheVetor(nbs);
        System.out.println("O maior valor do vetor foi: "+maiorDoVetor(nbs));
    }
    
    static void preencheVetor(int[] v) {
        Scanner sc= new Scanner(System.in);
        for (int i=0; i<v.length; i++){
            System.out.print(i+1+"| Digite um numero: ");
            v[i]= sc.nextInt();
        }
    }
    static int maiorDoVetor(int[] v){
        int[] vetor= v;
        Arrays.sort(vetor);
        return vetor[vetor.length-1];
    }
    
}
