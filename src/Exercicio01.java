//Nome: Nicolas Ribeiro 
//Matricula: 1222010390
//Crie uma função chamada imprimirArray que recebe um array de inteiros e imprime cada elemento na tela, um por linha. No main, declare um array com 5 valores e chame a função.
//Requisitos: função void com parametro do tipo int[], usar loop for, pra percorrer o array, chamar função pelo main.


public class Exercicio01 {
    public static void main(String[] args) throws Exception {
        System.out.println("Entrada: " + "{1, 2, 3, 4, 5}");
        int[] array = {1,2,3,4,5}; // Exemplo de array com 5 valores
        imprimirArray(array);
    }

    public static void imprimirArray(int[] arr) {
        System.out.println("Saída:");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
