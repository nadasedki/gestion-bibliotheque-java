package entites;



public class Empreint {
	private String cin;
	private String date_emp;
	private String date_retour;
	//private String rendu;
	private String id ;
	private String element ;
	public String getCin() {
		return cin;
	}
	public void setCin(String cin) {
		this.cin = cin;
	}
	public String getDate_emp() {
		return date_emp;
	}
	public void setDate_emp(String date_emp) {
		this.date_emp = date_emp;
	}
	public String getDate_retour() {
		return date_retour;
	}
	public void setDate_retour(String date_retour) {
		this.date_retour = date_retour;
	}
	/*
	public String isRendu() {
		return rendu;
	}
	public void setRendu(String rendu) {
		this.rendu = rendu;
	}*/
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public Empreint(String cin, String date_emp, String date_retour,  String id,String element) {
		super();
		this.cin = cin;
		this.date_emp = date_emp;
		this.date_retour = date_retour;
		this.element = element;
		this.id = id;
	}
	public Empreint() {
		// TODO Auto-generated constructor stub
	}
	public String getElement() {
		return element;
	}
	public void setElement(String element) {
		this.element = element;
	}
	
}
