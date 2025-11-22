package ex1;

import java.util.Scanner;

public class SommeN {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		System.out.print("Entrez la valeur de n : ");
		int n = sc.nextInt();

		double somme = 0.0;

		for (int i = 1; i <= n; i++) {
			somme += 1.0 / i;  
		}

		System.out.println("La somme des " + n + " premiers est : " + somme);
		sc.close();
	}

}
