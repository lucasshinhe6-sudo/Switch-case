package Exercíciosswitchcase;

import java.util.Scanner;

public class DesTernário1 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		double nota1 = 6;
		double nota2 = 7;
		double nota3 = 8;
		double nota4 = 5;
		
		double media = (nota1 + nota2 + nota3 + nota4)/4;
		String msg = media > 6 ? "Aprovado" : "Reprovado";
		System.out.println(msg);
	}

}
