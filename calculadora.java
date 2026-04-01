package ternarioswitch;

import java.util.Scanner;

public class calculadora {

	public static void main(String[] args) {
		
        double valor1, valor2, resultado;
        int opcao;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro valor: ");
        valor1 = scanner.nextDouble();

        System.out.print("Digite o segundo valor: ");
        valor2 = scanner.nextDouble();

        System.out.println("Escolha a operação:");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");
        opcao = scanner.nextInt();

        switch (opcao) {
            case 1:
                resultado = valor1 + valor2;
                System.out.println("Resultado: " + resultado);
                break;

            case 2:
                resultado = valor1 - valor2;
                System.out.println("Resultado: " + resultado);
                break;

            case 3:
                resultado = valor1 * valor2;
                System.out.println("Resultado: " + resultado);
                break;

            case 4:
                if (valor2 != 0) {
                    resultado = valor1 / valor2;
                    System.out.println("Resultado: " + resultado);
                } else {
                    System.out.println("Erro: divisão por zero!");
                }
                break;

            default:
                System.out.println("Opção inválida!");
        }

        scanner.close();
	}
}
