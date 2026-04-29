//Nome: Nicolas Ribeiro
//Matricula: 1222010390
//Crie uma função chamada contarPares que recebe um array de inteiros e retorna a quantidade de números pares presentes no array. No main, exiba esse total.

public class Exercicio04 {
    public static void main(String[] args) {
        int[] array = {2,2,2,2,2,4,5,4,2,3,3,2,3};
        int resultado = contarPares(array);//Chamando a funcao para contar os numeros pares do array.
        System.out.println("A quantidade de números pares no array é: " + resultado);
    }

    public static int contarPares(int[] arr) {//Funcao para percorrer o array e contar os numeros pares
        int contador = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) { //Verificando se o numero é par
                contador++;
            }
        }
        return contador;
    }
}
