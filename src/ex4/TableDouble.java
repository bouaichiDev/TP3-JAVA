package ex4;
import java.util.Iterator;

import ex4.Table;
public class TableDouble {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double[][] tab1 = {
		            {1, 2, 3},
		            {4, 5, 6},
		            {7, 8, 9}
		        };
		 System.out.println("Test Fn Affiche");
		Table.affiche(tab1);
		System.out.println("Test Fn Regulier");
		boolean resRegulier= Table.regulier(tab1);
		if(resRegulier)
			System.out.println("La table regulier");
		else
			System.out.println("La table non regulier");
		System.out.println();
		 System.out.println("Test Fn SommeLigne");
		 double[] resSommeLigne= Table.SommeLigne(tab1);
		 for (double i : resSommeLigne) {
			System.out.println(i);
		}
		 System.out.println();
		 System.out.println("Test Fn Somme");
		
		 double[][] tab2 = {
		            {1, 2, 3},
		            {4, 5, 6},
		            {7, 8, 9}
		        };
		double[][] resSomme= Table.Somme(tab1,tab2);
		if(resSomme!=null)
			Table.affiche(resSomme);
		else
			System.out.println("Tables non regulier");
	}

}
