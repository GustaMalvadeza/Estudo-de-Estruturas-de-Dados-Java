
import java.util.Random;

public class questao1 {
    public static void main(String[] args) {
        double[][] matriz = ramdomMatriz(10,10);
        System.out.println("Matriz: ");
        viewMatriz(matriz);
        System.out.println("Diagonal: ");
        diagonal(matriz);

    }
        static double[][] ramdomMatriz(int n1, int n2){
            double[][] m= new double[n1][n2];
            Random random = new Random();
            for (int i=0; i<m.length;i++) {
                for (int j=0; j<m[0].length;j++) {
                    m[i][j] = random.nextInt(21);
                }
            } return m;
        }

        static void diagonal(double[][] m) {
            if (m.length == m[0].length){
                for (int i=0; i<m.length; i++){
                    System.out.print(m[i][i] + " ");
                }
            }
        }
        static void viewMatriz(double[][] m) {
            for (int i=0; i<m.length;i++) {
                for (int j=0; j<m[0].length;j++) {
                    System.out.print(m[i][j] + " ");
                }
                System.out.println();
            }
        }

}
