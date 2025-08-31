public class Questao03 {
    public static void main(String[] args) {
        // Declaração de variáveis
        double n1;

        // Capturando dados
        System.out.println(
                "Programa que exibe os quadrados dos números digitados e só para quando um número negativo for digitado.");
        System.out.println("Digite um número inteiro positivo: ");
        n1 = Double.parseDouble(System.console().readLine());

        // Processamento e saída de dados
        while (n1 >= 0) {
            System.out.println("O quadrado de " + n1 + " é: " + (n1 * n1));
            System.out.println("Digite outro número (negativo para sair): ");
            n1 = Double.parseDouble(System.console().readLine());
        }
    }
}
