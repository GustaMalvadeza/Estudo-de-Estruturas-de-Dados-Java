package lista10matrizes;

import java.util.Random;
import java.util.Scanner;

public class questao1 {
    public static void main(String[] args) {
        int[][] matrizA = new int[8][12];
        int[][] matrizB = new int[12][1];
        int[][] matrizC;
        matrizA= ramdomMatriz(matrizA);
        matrizB= ramdomMatriz(matrizB);
        matrizC= multiplicaMatriz(matrizA, matrizB);
        mostrarMatriz(matrizA);
        System.out.println();
        mostrarMatriz(matrizB);
        System.out.println();
        mostrarMatriz(matrizC);
    }



    static int[][] multiplicaMatriz(int[][] m1, int[][] m2){

        if (m1[0].length != m2.length){
            System.out.println("As matrizes não podem ser multiplicadas!");
            return null;
        }
        int[][] m3= new int[m1.length][m2[0].length];
        for (int i = 0; i < m1.length; i++) {
            for (int j = 0; j < m2[0].length; j++) {
                for (int k = 0; k < m1[0].length; k++) {
                    m3[i][j] += m1[i][k] * m2[k][j];
                }
            }
        } return m3;
    }
    static void mostrarMatriz(int[][] m){
        if (m==null){
            System.out.println("A matriz não tem valor");
            return;
        }
        for (int i = 0; i <m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                System.out.print(m[i][j]+" ");
            }
            System.out.println();
        }
    }
    static int[][] preencheMatriz(int[][] m){
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print(i+" "+j+" | Digite o numero da posição: ");
                m[i][j]= sc.nextInt();
            }
        }return m;
    }
    static int[][] ramdomMatriz(int[][] m){
        Random rand= new Random();
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                m[i][j]= rand.nextInt(1,10);
            }
        }return m;

    }
}
