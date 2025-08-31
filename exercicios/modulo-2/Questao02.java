public class Questao02 {
    public static void main(String[] args) {
        // Declaração de variáveis
        int n;
        int soma = 0;
        int somaQuadrados = 0;
        int i = 1;

        // Capturando dados
        System.out.println("Digite um número inteiro positivo: ");
        n = Integer.parseInt(System.console().readLine());

        // Processamento e saída de dados
        while (i <= n) {
            soma = soma + i;
            somaQuadrados += i * i;
            i = i + 1;
        }

        double media = 0;
        if (n > 0) {
            media = (double) soma / n;
        }

        System.out.println("Somatório: " + soma);
        System.out.println("Soma dos quadrados: " + somaQuadrados);
        System.out.println("Média: " + media);
    }
}