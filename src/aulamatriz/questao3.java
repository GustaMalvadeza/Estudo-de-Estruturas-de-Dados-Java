public class questao3 {
    public static void main(String[] args) {
        int[][] v= fibonaciMatriz(5, 5);
        viewMatriz(v);
    }

    static int[][] fibonaciMatriz(int n1, int n2){
        int[][] m= new int[n1][n2];
        int a=0, b=1, c;
        for (int i=0; i<m.length;i++) {
            for (int j=0; j<m[0].length;j++) {
                m[i][j] =a;
                c = a + b;
                a = b;
                b = c;
            }
        } return m;
    }
    static void viewMatriz(int[][] m) {
        for (int i=0; i<m.length;i++) {
            for (int j=0; j<m[0].length;j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }

}
