package lista10matrizes;

public class questao3 {
    public static void main(String[] args) {
        int[][] matriz1 = {
                {1, 0, 0, 0},
                {0, 1, 0, 0},
                {0, 0, 1, 0},
                {0, 0, 0, 1}};
        int[][] matriz2 = {
                {1, 0, 0, 0},
                {0, 1, 0, 0},
                {0, 0, 1, 1},
                {1, 0, 0, 1}};
        verificarPermutaçao(matriz1);
        verificarPermutaçao(matriz2);
    }

    static void verificarPermutaçao(int[][] m) {
        int soma = 0;
        if (m.length != m[0].length) {
            System.out.println("A matriz não é (n x n), não possui linhas e colunas iguais");
            return;
        }
        for (int h = 0; h < m.length; h++) {
            for (int y = 0; y < m[0].length; y++) {
                if ((m[h][y]!=1)&&(m[h][y]!=0)){
                    System.out.println("Não é permutação");
                    return;
                }
            }
        }
        for (int i = 0; i < m.length; i++) {
            soma = 0;
            for (int j = 0; j < m[0].length; j++) {
                soma += m[i][j];
            }
            if (soma != 1) {
                System.out.println("Não é permutação");
                return;
            }
        }
        for (int k = 0; k < m[0].length; k++) {
            soma = 0;
            for (int l = 0; l < m.length; l++) {
                soma += m[l][k];
            }
            if (soma != 1) {
                System.out.println("Não é permutação");
                return;
            }
        }
        System.out.println("É permutação");
    }
}