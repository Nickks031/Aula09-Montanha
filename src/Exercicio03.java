//Nome: Nicolas Ribeiro
//Matricula: 1222010390
//Crie uma função chamada encontrarMaior que recebe um array de inteiros e retorna o maior valor encontrado. No main, exiba esse valor.

public class Exercicio03 {
    public static void main(String[] args) {
       int[] array = {44, 2, 3, 7, 5};
       int resultado = encontrarMaior(array);
       System.out.println("O maior valor do array é: " + resultado);
    }

    public static int encontrarMaior(int[] arr) {
        int maior = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > maior) {
                maior = arr[i];
            }
        }
        return maior;
    }
}
