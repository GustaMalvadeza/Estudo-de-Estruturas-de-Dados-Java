
package lista07strings;

import java.util.Scanner;


public class questao3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Escreva uma leta e uma palavra: ");
        char letra= sc.next().charAt(0);
        String palavra= sc.next();
        System.out.println(cont(letra, palavra));
    }
    public static Integer cont(char letra, String palavra){
        int cont = 0;
        for (int i = 0; i < palavra.length(); i++) {
            if (palavra.charAt(i) == letra) {
                cont++;
            }
        }
        return cont;
    }

}
