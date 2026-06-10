package lista11matrizes;

import java.util.Scanner;

public class questao4 {
    public static void main(String[] args) {
        String[] alunos= new String[5];
        int[][] notas= new int[5][4];
        alunos= preencheAlunos(alunos);
        notas= preenoheNotas(alunos, notas);
        viewMatriz(alunos, notas);
    }
    static String[] preencheAlunos(String[] v) {
        Scanner sc= new Scanner(System.in);
        for (int i =0; i<v.length; i++) {
            System.out.print((i+1)+"| "+"Qual o nome do aluno?: ");
            v[i]= sc.nextLine();
        }
        return v;
    }
    static int[][] preenoheNotas(String[] v, int[][] m) {
        Scanner sc= new Scanner(System.in);
        for (int i =0; i<m.length; i++) {
            for (int j =0; j<m[0].length; j++) {
                System.out.print("Qua a nota do aluno "+v[i]+"? |"+(i+1)+"|: ");
                m[i][j]= sc.nextInt();
            }
        }
        return m;
    }
    static void viewMatriz(String[] v, int[][] m) {
        float media, soma=0;
        for(int i=0; i<m.length; i++) {
            soma=0;
            media=0;
            for(int j=0; j<m[0].length; j++) {
                soma+= m[i][j];
            }
            media= soma/m[0].length;
            System.out.println("O aluno "+v[i]+" teve media: "+media);
        }
    }

}