package PrimeiraAvaliaçao; // Corrigido também o nome do pacote (sem ç)

import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] notas = new double[8];
        double[] mediasBimestrais = new double[4];
        double[] mediasSemestrais = new double[2];

        // Entrada das 8 notas (2 por bimestre)
        System.out.println("Digite as 8 notas do aluno (duas por bimestre):");
        for (int i = 0; i < 8; i++) {
            System.out.print("Nota " + (i + 1) + ": ");
            notas[i] = input.nextDouble();
        }

        // Cálculo das médias bimestrais
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i * 2] + notas[i * 2 + 1]) / 2;
        }

        // Cálculo das médias semestrais
        mediasSemestrais[0] = (mediasBimestrais[0] + mediasBimestrais[1]) / 2; // 1º semestre
        mediasSemestrais[1] = (mediasBimestrais[2] + mediasBimestrais[3]) / 2; // 2º semestre

        // Cálculo da média final
        double mediaFinal = (mediasSemestrais[0] + mediasSemestrais[1]) / 2;

        // Exibição dos resultados
        System.out.println("\n--- RESULTADOS ---");
        for (int i = 0; i < 4; i++) {
            System.out.printf("Média do %dº bimestre: %.2f\n", i + 1, mediasBimestrais[i]);
        }

        System.out.printf("Média do 1º semestre: %.2f\n", mediasSemestrais[0]);
        System.out.printf("Média do 2º semestre: %.2f\n", mediasSemestrais[1]);
        System.out.printf("Média final do ano: %.2f\n", mediaFinal);

        input.close();
    }
}
