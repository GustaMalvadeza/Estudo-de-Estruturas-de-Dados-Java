/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lista09vetores;

import java.util.Scanner;

/**
 *
 * @author g8072
 */
public class questao4 {
    static int t1, t2, razao;
    static int[] pa = new int[20];
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        decobreRazao();
        preenchePa();
        mostraPa();
    }
    
    static void decobreRazao(){
        System.out.print("Qual primeiro termo: ");
        t1= sc.nextInt();
        System.out.print("Qual segundo termo: ");
        t2= sc.nextInt();
        razao= t2-t1;
    }
    static void preenchePa(){
        for (int i=0; i<pa.length; i++){
            pa[i]=t1;
            t1+= razao;
        } 
    }
    static void mostraPa(){
        for(int i=0; i<pa.length; i++){
            System.out.print("|"+pa[i]);
        }
        System.out.print("|");
    }
    
}
