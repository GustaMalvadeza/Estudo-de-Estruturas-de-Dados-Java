package lista10matrizes;

import java.util.Random;

public class questao2 {
    public static void main(String[] args) {
        int[][] matriz1= new int[100][100], matriz2;
        int rangein= 1, rangeend= 1000;
        ramdomMatriz(matriz1, rangein, rangeend);
        matriz2= numerosMostrados(matriz1, rangein, rangeend);
        mostrarMatriz(matriz2);
    }
    static int[][] ramdomMatriz(int[][] m, int in, int end){
        Random rand= new Random();
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                m[i][j]= rand.nextInt(in,end);
            }
        }return m;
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
    static int[][] numerosMostrados(int[][] m, int in, int end){
        int[][] m2= new int[1000][2];
        int cont,p=0;
        for (int i = in; i < end; i++) {
            cont=0;
            for (int j = 0; j < m.length; j++) {
                for (int k = 0; k < m[0].length; k++) {
                    if (i== m[j][k]){
                        cont++;
                    }
                }
            }
            if (cont>0) {
                m2[p][0] = i;
                m2[p][1] = cont;
                p++;
            }
        }return m2;
    }
}
