package upe.p2.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class ExercicioDois {
	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		
		final double PI = 3.14159;
		double raio, area;
		Scanner sc = new Scanner(System.in);
		raio = sc.nextDouble();
		/*aqui posso utilizar raio * raio*/
		area = PI * (Math.pow(raio, 2));
		
		sc.close();
		
		System.out.printf("A area do circulo é: %.4f%n", area);
	}
}
