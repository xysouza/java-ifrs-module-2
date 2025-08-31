/* Programa que recebe várias idades, mostra a média das idades e só finaliza se digitar 0. */

public class Questao04 {
  public static void main(String[] args) {
    // Declaração de variáveis
    int idade;
    int soma_Idades = 0;
    int count = 0;

    // Capturando dados
    System.out.println("Digite uma idade (0 para sair): ");
    idade = Integer.parseInt(System.console().readLine());

    // Processamento de dados
    while (idade != 0) {
      soma_Idades += idade;
      count += 1;
      System.out.println("Digite outra idade (0 para sair): ");
      idade = Integer.parseInt(System.console().readLine());
    }

    double media_Idades = 0;
    if (count > 0) {
      media_Idades = (double) soma_Idades / count;
    }

    // Saída de dados
    System.out.println("Média das idades: " + media_Idades);
  }
}
