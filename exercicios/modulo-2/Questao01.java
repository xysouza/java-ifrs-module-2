public class Questao01 {
	public static void main(String[] args) {
		//Declarando variáveis
		double contador, soma, numero;
		
		// Capturando e manipulando dados
		soma = 0;
		contador = 1;
		
		while (contador <= 10) {
			System.out.printf("Digite o número %.0f : \n", contador);
			numero =  Double.parseDouble(System.console().readLine());
			
			soma = soma + numero;
			contador= contador + 1;
		}			
		
		System.out.printf("O resultado da soma dos dez número é: %.0f", soma);
	}
}