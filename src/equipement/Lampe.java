package equipement;

public class Lampe {

	// attributs :
	private int luminosite;
	private boolean etat = false;

	// méthode
	public void allumer() {
		if (etat) {
			System.out.println("Je suis déjà allumée...");
			return;
		}
		etat = true;
	}

	public void eteindre() {
		if (!etat) {
			System.out.println("Je ne peux pas éteindre une lampe éteintes...");
			return;
		}
		etat = false;
	}

	public void etat() {
		System.out.println("Lampe : " + (etat ? "allumee" : "eteinte"));
	}

}
