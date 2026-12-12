/*

Dado o array int[] leituras = {12, -5, 0, 23, 8, -1, 15};, percorra os elementos usando for-each e calcule a
média aritmética apenas dos números maiores que zero. No final, use o operador ternário (? :) para imprimir
a média com duas casas decimais via printf (caso haja positivos) ou 0.00 (caso o array só tenha zeros ou
negativos, evitando divisão por zero).

*/

class Exercicio1Java {
    public static void main(String[] args){

        int[] leituras = {12, -5, 0, 23, 8, -1, 15};
        float soma = 0;
        int qtdPositivos = 0;
        for (int i : leituras){
            if (i > 0) {
                soma += i;
                qtdPositivos++;
            }
        }
        float media =  (qtdPositivos > 0) ? soma / qtdPositivos : 0;

        System.out.printf("A média é %.2f%n", media);
    }
}