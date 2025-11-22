package ex3;

import java.util.Scanner;

public class CarreImpair {

	public static void AfficheCarre(int n) {
		int ValueImpaire=1;
		int[] tab=new int[n];
		for (int i = 0; i < n; i++) {
			tab[i]=ValueImpaire*ValueImpaire;
			System.out.println(ValueImpaire + " carré  =" + tab[i]);
			ValueImpaire +=2;
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Combien de valeurs : ");
		int n = sc.nextInt();
		AfficheCarre(n);
	}

}
