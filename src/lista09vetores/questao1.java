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
public class questao1 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int[] vector=new int[20];
        System.out.println(Arrays.toString(preencheVetor(vector)));
    }

    static int[] preencheVetor(int[] vector){
        int n, cont1=10, cont2=0;
        int[] v = vector;
        for (int i=0;i<v.length; i++){
            n= sc.nextInt();
            if (n%2== 0){
                if (v[cont1]==0){
                    v[cont1]=n;
                    cont1++;
                }else{
                    System.out.println("Vetor par esta cheio");
                }
            }else{
                if(v[cont2]==0){
                    v[cont2]=n;
                    cont2++;
                }
                else{
                    System.out.println("Vetor impar esta cheio");
                }
            }
        }
        return v;

    }


}
