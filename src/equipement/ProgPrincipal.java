package equipement;

public class ProgPrincipal {

	public static void main(String[] args) {
		System.out.println("Bonjour !");

		Lampe l1 = new Lampe(); // comme en C une variable déclarée est non initialisée
		Lampe l2 = new Lampe(); // comme en C une variable déclarée est non initialisée
		l1.allumer();
		l1.etat();
		l2.etat();
	}

}
