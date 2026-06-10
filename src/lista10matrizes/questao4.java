package lista10matrizes;

public class questao4 {
    public static void main(String[] args) {
        long[][] matriz= new long[20][20];
        piramedePascal(matriz);
        mostrarPiramede(matriz);

    }
    static long[][] piramedePascal(long[][] m){
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j <= i; j++) {
                if (j==0 || i==j){
                    m[i][j]=1;
                }else{
                    m[i][j]= m[i-1][j-1]+m[i-1][j];
                }
            }
        }
        return m;
    }
    static void mostrarPiramede(long[][] m) {
        int cont=m.length-1;
        if (m == null) {
            System.out.println("A matriz não tem valor");
            return;
        }
        for (int i = 0; i < m.length; i++) {
            System.out.print(" ".repeat(cont));
            cont--;
            for (int j = 0; j < m[0].length; j++) {
                if (m[i][j]!=0){
                    System.out.print(m[i][j]+ " ");
                }
            }
            System.out.println();
        }
    }
}
