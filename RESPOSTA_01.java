package AVALIACAO;

import java.util.Scanner;

public class RESPOSTA_01 {
    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite seu nome: ");
        String nome = input.nextLine();

        System.out.println("Digite sua primeira nota: ");
        float nota = input.nextFloat();

        System.out.println("Digite sua segunda nota: ");
        float nota2 = input.nextFloat();

        System.out.println("Digite sua terceira nota: ");
        float nota3 = input.nextFloat();

        System.out.println("Digite sua quarto nota: ");
        float nota4 = input.nextFloat();

        System.out.println("Digite sua quinta nota: ");
        float nota5 = input.nextFloat();

        System.out.println("Digite sua sexta nota: ");
        float nota6 = input.nextFloat();

        System.out.println("Digite sua sétima nota: ");
        float nota7 = input.nextFloat();

        System.out.println("Digite sua oitava nota: ");
        float nota8 = input.nextFloat();

        System.out.print("PRIMEIRA NOTA: " + nota);
        System.out.print(" | SEGUNDA NOTA: " + nota2);
        System.out.print(" | TERCEIRA NOTA: " + nota3);
        System.out.print(" | QUARTA NOTA: " + nota4);
        System.out.print(" | QUINTA NOTA: " + nota5);
        System.out.print(" | SEXTA NOTA: " + nota6);
        System.out.print(" | SÉTIMA NOTA: " + nota7);
        System.out.println(" | OITAVA NOTA: " + nota8);

        float bimestre_1 = (nota + nota2) / 2;
        System.out.print("BIMESTRE 1: " + bimestre_1);

        float bimestre_2 = (nota3 + nota4) / 2;
        System.out.print(" | BIMESTRE 2: " + bimestre_2);

        float bimestre_3 = (nota5 + nota6) / 2;
        System.out.print(" | BIMESTRE 3: " + bimestre_3);

        float bimestre_4 = (nota7 + nota8) / 2;
        System.out.println(" | BIMESTRE 4: " + bimestre_4);

        float semestre_1 = (bimestre_1 + bimestre_2) / 2;
        System.out.print("SEMESTRE 1: " + semestre_1);

        float semestre_2 = (bimestre_3 + bimestre_4) / 2;
        System.out.println(" | /SEMESTRE 2: " + semestre_2);

        float mediafinal = (semestre_1 + semestre_2) / 2;
        System.out.println("MÉDIA FINAL: " + mediafinal);

        System.out.println(nome);
        System.out.println(mediafinal >= 6 ? "APROVADO" : "REPROVADO");
    }
}
