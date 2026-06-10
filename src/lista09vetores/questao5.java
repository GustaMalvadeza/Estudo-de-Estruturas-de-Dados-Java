package lista09vetores;


import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author g8072
 */
public class questao5 {
    
    static Scanner sc= new Scanner(System.in);
    static int[] vector = new int[10];
    static int n=0;
    
    public static void main(String[] args) {
        preencheVetor();
        viewVector();
    }
    static void preencheVetor(){
        for (int i=0; i< vector.length; i++){
            System.out.print(i+1+"| Informe um valor: ");
            n= sc.nextInt();
            if (n%2==0){
                vector[i] = n;
            } else{
                System.out.println("Apenas numeros primos são permitidos!");
                i-=1;
            }
        }
    }
    static void viewVector(){
        for (int i=0;i<vector.length;i++){
            System.out.print("|"+ vector[i]);
        }
        System.out.print("|");
    }
    
}
