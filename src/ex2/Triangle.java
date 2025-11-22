package ex2;

import java.util.Scanner;

public class Triangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
		Scanner sc = new Scanner(System.in);

		System.out.print("Entrez la hauteur : ");
		int hauteur = sc.nextInt();
 
		for (int i = 1; i <= hauteur; i++) {
 
			for (int j = 1; j <= hauteur - i; j++) {
				System.out.print(" ");
			}
 
			for (int k = 1; k <= 2 * i - 1; k++) {
				System.out.print("*");
			}
 
			System.out.println();
		}
	}

}
