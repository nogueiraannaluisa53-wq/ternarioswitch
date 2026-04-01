package ternarioswitch;

import java.util.Scanner;

public class ternario2 {

	public static void main(String[] args) {

		double a;
		String resultado;

		Scanner ler = new Scanner(System.in);

		System.out.print("Informe um valor: ");
		a = ler.nextDouble();

		resultado = (a % 5 == 0) ? "O número " + a + " é múltiplo de 5" : "O número " + a + " não é múltiplo de 5";

		System.out.println(resultado);

		ler.close();
	}
}
