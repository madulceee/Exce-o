package Exceção;

import java.util.Scanner;

public class Exercicio1 {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		int a, b;
		
		System.out.println("Informe o primeiro valor: ");
		a = ler.nextInt();
		
		System.out.println("Informe o segundo valor: ");
		b = ler.nextInt();
		
		System.out.println("Resultados");
		System.out.println("Soma " + (a+b));
		System.out.println("Substração: " + (a-b));
		System.out.println("");

	}

}
