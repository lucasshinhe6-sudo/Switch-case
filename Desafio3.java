package Exercíciosswitchcase;

import java.util.Scanner;

public class Desafio3 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		int t;
		System.out.println("Informe o tempo:");
		t = ler.nextInt();
		
		String aumento = t >= 3 ? "Aumento de 7%" : "Aumento de 5%";
		System.out.println(aumento);
	}

}
