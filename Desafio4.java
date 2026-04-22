package Exercíciosswitchcase;

import java.util.Scanner;

public class Desafio4 {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

        System.out.println("qual ano deseja saber?");

        int ano = ler.nextInt();

        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
            System.out.println("Ano bissexto");
        } else {
            System.out.println("Não é ano bissexto");
        }

        ler.close();

	}

}
