package upe.p2.exercicios;

import java.util.Locale;
import java.util.Scanner;

public class ExercicioQuatro {
	//posso utilizar o novo padrao void main(){}
	public static void main(String[] args) {

		Locale.setDefault(Locale.US);

		Scanner sc = new Scanner(System.in);

		String produto;
		int codigo;
		int quantidade;
		double valorUnitario;
		double percentualDesconto;
		double valorBruto;
		double valorDesconto;
		double valorFinal;
		
		//aqui posso utilizar o novo padrão IO.println();
		System.out.print("Descricao do produto: ");
		produto = sc.nextLine();

		System.out.print("Codigo do produto: ");
		codigo = sc.nextInt();

		System.out.print("Quantidade: ");
		quantidade = sc.nextInt();

		System.out.print("Valor unitario: ");
		valorUnitario = sc.nextDouble();

		System.out.print("Percentual de desconto: ");
		percentualDesconto = sc.nextDouble();

		valorBruto = quantidade * valorUnitario;

		valorDesconto = valorBruto * percentualDesconto / 100.0;

		valorFinal = valorBruto - valorDesconto;

		System.out.println();
		System.out.println("----------------------------------------");
		System.out.println("RELATORIO DE COMPRA");
		System.out.println("----------------------------------------");

		System.out.printf("Produto: %s%n", produto);
		System.out.printf("Codigo: %d%n", codigo);
		System.out.printf("Quantidade: %d%n", quantidade);
		System.out.printf("Valor unitario: R$ %.2f%n", valorUnitario);
		System.out.printf("Valor bruto: R$ %.2f%n", valorBruto);
		System.out.printf("Desconto: R$ %.2f%n", valorDesconto);
		System.out.printf("VALOR FINAL: R$ %.2f%n", valorFinal);

		System.out.println("----------------------------------------");

		sc.close();
	}
}
