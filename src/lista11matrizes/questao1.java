package lista11matrizes;

public class questao1 {
    public static void main(String[] args) {
        int[][] matriz= new int[6][6];
        matriz= preencheColuna(matriz);
        viewMatriz(matriz);

    }
    static int[][] preencheColuna(int[][] m) {
        int cont=1;
        for(int i=0; i<m[0].length; i++) {
            for(int j=0; j<m.length; j++) {
                m[j][i]= cont;
                cont++;
            }
        }
        return m;
    }
    static void viewMatriz(int[][] m) {
        for(int i=0; i<m.length; i++) {
            for(int j=0; j<m[0].length; j++) {
                System.out.print(m[i][j]+ " ");
            }
            System.out.println();
        }
    }
}