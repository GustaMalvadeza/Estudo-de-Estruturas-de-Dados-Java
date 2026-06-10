package lista10matrizes;

public class questao5 {
    public static void main(String[] args) {
        int[][] matriz = {
                {0, 0, 0, 5, 0, 0, 0, 0, 0, 0},
                {0, 2, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 8, 0, 0},
                {9, 0, 0, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 1, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 0, 4},
                {0, 0, 3, 0, 0, 0, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 7, 0, 0, 0, 0},
                {0, 0, 0, 0, 0, 0, 0, 0, 6, 0},
                {0, 0, 0, 0, 4, 0, 0, 0, 0, 0}
        };

        matriz= diagonalMAX(matriz);
        mostrarMatriz(matriz);

    }
    static int[][] diagonalMAX(int[][]m){
        int index= 0;
        int temp;
        for (int i = 0; i < m.length; i++) {
            index=0;
            temp=m[i][0];
            for (int j = 0; j < m[0].length; j++) {
                if (temp <m[i][j]){
                    temp= m[i][j];
                    index=j;
                }
            }
            temp= m[i][i];
            m[i][i]=m[i][index];
            m[i][index]= temp;
        }
        return m;
    }
    static void mostrarMatriz(int[][] m) {
        if (m == null) {
            System.out.println("A matriz não tem valor");
            return;
        }
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }
}
