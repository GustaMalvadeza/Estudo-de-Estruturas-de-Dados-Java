package lista11matrizes;

public class questao3 {
    public static void main(String[] args) {
        String[][] matriz= new String[4][4];
        matriz= preencheColuna(matriz);
        viewMatriz(matriz);
    }
    static String[][] preencheColuna(String[][] m) {
        for(int i=0; i<m.length; i++) {
            for(int j=0; j<m[0].length; j++) {
                if (i>j) {
                    m[i][j]= "-1";
                }else if (i==j) {
                    m[i][j]= " "+0;
                }else {
                    m[i][j]= " "+1;
                }
            }
        }
        return m;
    }
    static void viewMatriz(String[][] m) {
        for(int i=0; i<m.length; i++) {
            for(int j=0; j<m[0].length; j++) {
                System.out.print(m[i][j]+ " ");
            }
            System.out.println();
        }
    }
}