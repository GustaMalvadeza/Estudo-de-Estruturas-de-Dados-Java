
package lista07strings;

import java.util.Scanner;


public class questao2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escreva um numero e uma sequencia de numeros: ");
        int nun= sc.nextInt();
        int nun_sequence= sc.nextInt();
        System.out.println(cont(nun, nun_sequence));
    }
    public static Integer cont(int nun, int nun_sequence) {
    String sequencia = Integer.toString(nun_sequence);
    char procurado = Integer.toString(nun).charAt(0);
    int cont = 0;

    for (int i = 0; i < sequencia.length(); i++) {
        if (sequencia.charAt(i) == procurado) {
            cont++;
        }
    }
    return cont;
}

}
