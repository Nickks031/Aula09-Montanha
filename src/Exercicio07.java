//Nome: Nicolas Ribeiro
//Matricula: 1222010390
//Crie um sistema simples de cadastro e análise de notas para uma turma..

import java.util.Scanner;   

public class Exercicio07 {
    public static void main(String[] args) {
        double[] notas = lerNotas();
        exibirNotas(notas);
        double media = calcularMedia(notas);
        System.out.printf("A média da turma é: %.2f\n", media);
        double maiorNota = encontrarMaiorNota(notas);
        System.out.printf("A maior nota da turma é: %.2f\n", maiorNota);
        int aprovados = contarAprovados(notas);
        System.out.printf("Número de alunos aprovados: %d\n", aprovados);
    }

    public static double[] lerNotas() {
        Scanner entrada= new Scanner(System.in);
        double[] notas = new double[5];
        for (int i = 0; i < notas.length; i++) {
            System.out.printf("Digite a nota do aluno %d: ", i + 1);
            notas[i] = entrada.nextDouble();
        }
        return notas;
    }

    public static void exibirNotas(double[] notas) {
        System.out.println("Notas cadastradas:");
        for (int i = 0; i < notas.length; i++) {
            System.out.printf("Aluno %d: %.2f\n", i + 1, notas[i]);
        }
    }

    public static double calcularMedia(double[] notas) {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.length;
    }

    public static double encontrarMaiorNota(double[] notas) {
        double maior = notas[0];
        for (double nota : notas) {
            if (nota > maior) {
                maior = nota;
            }
        }
        return maior;
    }

    public static int contarAprovados(double[] notas) {
        int count = 0;
        for (double nota : notas) {
            if (nota >= 6.0) {
                count++;
            }
        }
        return count;
    }
}