/* Programa que calcula consumo médio do carro */

public class Questao05 {
    public static void main(String[] args) {
        // Declaração de variáveis
        int num_Viagens;
        double distancia, litros, consumo_Medio;
        double soma_Consumo_Medio = 0;

        // Capturando dados
        System.out.println("Digite o número de viagens: ");
        num_Viagens = Integer.parseInt(System.console().readLine());

        // Processamento de dados
        int i = 1;
        while (i <= num_Viagens) {
            System.out.printf("Digite a distância percorrida na viagem %d (em km): ", i);
            distancia = Double.parseDouble(System.console().readLine());
            System.out.printf("Digite a quantidade de litros consumidos na viagem %d (em litros): ", i);
            litros = Double.parseDouble(System.console().readLine());
            consumo_Medio = distancia / litros;
            soma_Consumo_Medio += consumo_Medio;
            i++;
        }
        // Consumo médio do carros
        double consumo_Medio_Carro = soma_Consumo_Medio / num_Viagens;

        // Saída de dados
        System.out.printf("O consumo médio do carro é: %.2f km/l", consumo_Medio_Carro);
    }
}
