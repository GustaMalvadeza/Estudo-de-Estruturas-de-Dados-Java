/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lista08vetores;

import java.util.Scanner;

public class questao2 {
    public static void main(String[] args) {
        String[] candidatos = {"Lula", "Flávio Bolsonaro", "Ronaldo Caiado", "Romeu Zema", "Ciro Gomes"};
        int[] votos = new int[5];
        votação(candidatos, votos);
    }
    public static void votação(String[] candidatos, int[] votos) {
        Scanner sc = new Scanner(System.in);
        int voto = 0;
        while (voto != -1) {
            System.out.println("(0) BRANCO");
            System.out.println("(1)" + candidatos[0]);
            System.out.println("(2)" + candidatos[1]);
            System.out.println("(3)" + candidatos[2]);
            System.out.println("(4)" + candidatos[3]);
            System.out.println("(5)" + candidatos[4]);
            System.out.println("(-1) FIM DA VOTAÇÃO");
            System.out.print("Seu resultado: ");
            voto = sc.nextInt();
            if (voto !=-1){
                switch (voto) {
                    case 1:
                        votos[0] +=1;
                        break;
                    case 2:
                        votos[1] +=1;
                        break;
                    case 3:
                        votos[2] +=1;
                        break;
                    case 4:
                        votos[3] +=1;
                        break;
                    case 5:
                        votos[4] +=1;
                        break;
                    default:
                }
            }
            else {
                for (int i=0; i<candidatos.length; i++){
                    System.out.println("O candidato " + candidatos[i] + " teve: "+ votos[i]);
                }
                int votos_vencedor = 0;
                String vencedor = "";
                for (int i=0; i<candidatos.length; i++){
                    if (votos[i]>votos_vencedor){
                        votos_vencedor = votos[i];
                        vencedor = candidatos[i];
                    }
                }
                System.out.println("E o vencedor foi " + vencedor + " com " + votos_vencedor +" votos");
            }
            System.out.println("");        }
    }
}
