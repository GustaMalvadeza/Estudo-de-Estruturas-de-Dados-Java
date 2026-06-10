/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lista08vetores;

import java.util.Scanner;

/**
 *
 * @author g8072
 */
public class questao5 {
    
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) throws InterruptedException {
        int[] vector = new int[10];
        game(vector);
        
    }
    static void game(int[] v) throws InterruptedException {
        String sequencia;
        int l=0;
        int f = 0;
        while (l!=-1){
            for (int i=0;i<v.length;i++){
                limparTerminal();
                v[i] = (int) (Math.random() * (3+(l*3)) + 1);
                for (int j=0; j<i+1; j++){
                    System.out.print(v[j] + " ");
                }
                Thread.sleep(3000);
                limparTerminal();
                System.out.print("Qual a sequencia?: ");
                sequencia= sc.nextLine();
                for (int h=0; h<i+1;h++){
                    if (v[h] != Integer.parseInt(Character.toString(sequencia.charAt(h)))){
                        System.out.println("Voce perdeu!");
                        i=-1;
                        break;
                    }
                }
                if (i== -1){
                    l=i;
                    break;
                }
                if (i!=v.length-1){
                System.out.println("Parabens!\nSua esquencia esta correta, vamos para o proximo numero da sequencia");
                }
            }
            if (l==-1){
                break;
            }
            System.out.println("Parabens, voce completou o nivel "+(int)(l+1)+" agora vamos para o nivel " + (int)(l+2));
            l=+1;
        }
    }

    public static void limparTerminal() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    
    
}
