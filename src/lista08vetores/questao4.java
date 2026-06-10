/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lista08vetores;

import java.util.Scanner;

/**
 *
 * @author g8072
 */
public class questao4 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int[] pa= new int[20];
        int termo;
        int razao;
        System.out.print("Qual o primeiro termo?: ");
        termo= sc.nextInt();
        System.out.print("Qual a razao?: ");
        razao= sc.nextInt();
        pa(termo, razao, pa);
        viewVector(pa);
    }
    
    static int[] pa(int n1, int n2, int[] v) {
        int termo = n1;
        int[] pa = v;
        for (int i=0; i<pa.length; i++){
            pa[i]=termo;
            termo+=n2;
        }
        return pa;
    }
    static void viewVector(int[] v){
        for (int i=0;i<v.length;i++){
            System.out.print("|"+ v[i]);
        }
        System.out.print("|");
    }
    
}
