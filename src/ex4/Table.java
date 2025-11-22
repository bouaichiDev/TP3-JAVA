package ex4;

public class Table {
	public static void affiche(double[][] tab) {
        for (int i = 0; i < tab.length; i++) {
            for (int j = 0; j < tab[i].length; j++) {
                System.out.print(tab[i][j] + " ");
            }
            System.out.println();
        }
    }
	public static boolean regulier(double [][] tab) {
		if(tab.length==0)return false;
		int lngFisrtLinge=tab[0].length;
		for (int i = 0; i < tab.length; i++) {
			if(tab[i].length!=lngFisrtLinge) return false;
		}
		return true;
	}
	public static double[] SommeLigne(double[][] tab) {
		double[] res=new double[tab.length];
		double some=0;
		for (int i = 0; i < tab.length; i++) {
			some=0;
			for (int j = 0; j < res.length; j++) {
				some+=tab[i][j];
			}
			res[i]=some;
		}
		return res;
	}
	public static double[][] Somme(double[][] tab1, double[][] tab2) {
		if (!regulier(tab1) || !regulier(tab2)) return null;
        if (tab1.length != tab2.length || tab1[0].length != tab2[0].length) return null;

        double[][] res = new double[tab1.length][tab1[0].length];
        for (int i = 0; i < tab1.length; i++) {
			for (int j = 0; j < tab1[i].length; j++) {
				res[i][j]=tab1[i][j]+tab2[i][j];
			}
		}
        
        return res;
	}
}
