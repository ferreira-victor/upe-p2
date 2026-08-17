package upe.p2.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class ExercicioTres {
	void main() {
		Locale.setDefault(Locale.US);
		
		String nome;
		int idade;
		double altura;
		char estadoCivil;
		
		IO.println("Digite seu nome completo: ");
		Scanner sc = new Scanner(System.in);
		nome = sc.nextLine();
		IO.println("Digite sua idade: ");
		idade = sc.nextInt();
		IO.println("Digite sua altura: ");
		altura = sc.nextDouble();
		IO.println("Digite C para Casado, S para solteiro e V para viúvo: ");
		estadoCivil = sc.next().charAt(0);
		
		System.out.println(nome);
		System.out.println(nome.toUpperCase());
		System.out.println("a quatidade de de caracteres do nome é: " + nome.length());
		System.out.println("Primeiro caractere do nome é: " + nome.charAt(0));
		System.out.println("A idade é: " + idade);
		System.out.printf("A altura é: %.2f%n ", altura);
		System.out.println("O estado civil informado é: " + estadoCivil);
		
		sc.close();
		
	}
}
