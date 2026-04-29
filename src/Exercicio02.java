//Nome: Nicolas Ribeiro
//Matricula: 1222010390
//Crie uma função chamada somarArray que recebe um array de inteiros e retorna a soma de todos os seus elementos. No main, exiba o resultado da soma.
//Função com retorno int, parametro do tipo int[], usar loop for pra percorrer o array, chamar função pelo main.

public class Exercicio02 {
    public static void main(String[] args) {
        int[] array = {5,5,5,5,5}; 
        int resultado = somarArray(array);
        System.out.println("A soma dos elementos do array é: " + resultado);
    }

    public static int somarArray(int[] arr) {
        int soma = 0;
        for (int i = 0; i < arr.length; i++) {
            soma = soma + arr[i];
        }
        return soma;
    }   
}
