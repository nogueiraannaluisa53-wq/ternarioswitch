package ternarioswitch;

import java.util.Scanner;

public class ternario1 {

	public static void main(String[] args) {

		double nota1, nota2, nota3, nota4, media;
		String resultado;

		Scanner ler = new Scanner(System.in);

		System.out.print("Informe primeira nota: ");
		nota1 = ler.nextDouble();

		System.out.print("Informe segunda nota: ");
		nota2 = ler.nextDouble();

		System.out.print("Informe terceira nota: ");
		nota3 = ler.nextDouble();

		System.out.print("Informe quarta nota: ");
		nota4 = ler.nextDouble();

		media = (nota1 + nota2 + nota3 + nota4) / 4;

		resultado = (media >= 6) ? "Aprovado " : "Reprovado ";

		System.out.println(resultado + media);

		ler.close();

	}
}
