package lista07strings;
import java.util.Scanner;

public class questao1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Escreva um nome");
        String nome = sc.nextLine();
        System.out.println(verificador(nome));
    }
    public static String verificador(String nome){
        String lower_nome = nome.toLowerCase();
        if (lower_nome.charAt(0) == 'a'){
            return nome;
        }
        else{
            return "o nome nao comeca com 'A'";
        }
    }
}
