package entites;

public class Comptable {
	private long somme;
    
	public Comptable() {
		
	}
	public Comptable(long somme) {
		super();
		this.somme = somme;
	}

	public long getSomme() {
		return somme;
	}

	public void setSomme(long somme) {
		this.somme = somme;
	}
}
