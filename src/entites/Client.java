package entites;

public class Client {
	
	
	private String nom;
	private String prenom;
	private String cin;
	private String date_naissance;
	private String adresse;
	private long n_telephone;
	
	private String premium;
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	public String getCin() {
		return cin;
	}
	public void setCin(String cin) {
		this.cin = cin;
	}
	public String getDate_naissance() {
		return date_naissance;
	}
	public void setDate_naissance(String date_naissance) {
		this.date_naissance = date_naissance;
	}
	public String getAdresse() {
		return adresse;
	}
	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}
	public long getN_telephone() {
		return n_telephone;
	}
	public void setN_telephone(long n_telephone) {
		this.n_telephone = n_telephone;
	}
	
	public String isPremium() {
		return premium;
	}
	public void setPremium(String string) {
		this.premium = string;
	}
	public Client(String nom, String prenom, String cin, String date_naissance, String adresse, long n_telephone,
			String premium) {
		super();
		this.nom = nom;
		this.prenom = prenom;
		this.cin = cin;
		this.date_naissance = date_naissance;
		this.adresse = adresse;
		this.n_telephone = n_telephone;
		
		this.premium = premium;
	}
	
	@Override
	public String toString() {
		return "Client [\n nom=" + nom + ", \n prenom=" + prenom + ",\n cin=" + cin + ", \n date_naissance=" + date_naissance
				+ ", \n adresse=" + adresse + ",\n n_telephone=" + n_telephone 
				+ ", \n premium=" + premium + "]";
	}
	public Client() {
		// TODO Auto-generated constructor stub
	}
	
}
