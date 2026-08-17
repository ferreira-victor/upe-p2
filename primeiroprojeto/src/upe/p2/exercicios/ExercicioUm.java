package upe.p2.exercicios;

import java.util.Scanner;

public class ExercicioUm {
	public static void main(String[] args) {
		int a, b, soma, diferenca, produto, div, resto;
		double divreal;
		Scanner sc = new Scanner(System.in);
		a = sc.nextInt();
		b = sc.nextInt();
		soma = a + b;
		diferenca = a - b;
		produto = a * b;
		div = a / b;
		resto = a % b;
		divreal = (double) a / b;

		System.out.println("A soma é: " + soma);
		System.out.println("A diferença é: " + diferenca);
		System.out.println("O produto é: " + produto);
		System.out.println("A divisão é: " + div);
		System.out.println("O resto da divisão é: " + resto);
		System.out.printf("A divisão real é: %.2f%n", divreal);

		sc.close();
	}
}
