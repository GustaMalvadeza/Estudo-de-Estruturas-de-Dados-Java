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
public class questao1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nomes = new String[4];
        int[] idades = new int[4];
        
        for (int i=0; i<nomes.length; i++) {
            System.out.println("Informe o nome e a idade da pessoa "+ (i+1) +" :");
            nomes[i] = sc.nextLine();
            idades[i] = sc.nextInt();
            sc.nextLine();
        }
        acima_media(nomes, idades);
    }
    
    public static float media(int[] idades){
        float media= 0;
        for (int i = 0; i<idades.length; i++){
            media+= idades[i];
        }
        return (float) media/idades.length;
    }
    public static void acima_media(String[] nomes, int[] idades) {
        float media_idades = media(idades);
        for (int i=0; i<idades.length; i++){
            if (idades[i]> media_idades){
                System.out.println("A pessoa: "+ nomes[i]+ " tem uma idade acima da media");
                System.out.println("Idade: "+ idades[i]);
                System.out.println("Idade Media: "+ media_idades);
            }
        }
    }
}
