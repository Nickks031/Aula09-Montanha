//Nome: Nicolas Ribeiro
//Matricula: 1222010390
//Crie uma função chamada calcularMedia que recebe um array de inteiros e retorna a média dos valores como um número double. No main, exiba a média formatada com duas casas decimais..


public class Exercicio05 {
    public static void main(String[] args) {
        int[] array = {10, 20, 30, 40, 50}; // Exemplo de array com 5 valores
        double media = calcularMedia(array);
        System.out.printf("A média dos valores do array é: %.2f\n", media);
    }

    public static double calcularMedia(int[] arr) {
        int soma = 0;
        for (int i = 0; i < arr.length; i++) {
            soma = soma + arr[i];
        }
        return (double) soma / arr.length;
    }

}
