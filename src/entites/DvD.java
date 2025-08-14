package entites;



public class DvD extends Video{


private String idDvd ;//un identifiant
private String developeur ;
public DvD(long nbrElem, long annee, String description, String titre, String editeur,String developeur,String iddvd ) {
	super(nbrElem, annee, description, titre, editeur);
	this.idDvd  = iddvd;
	this.developeur=developeur;
}
public DvD() {
	// TODO Auto-generated constructor stub
}
public String getIdDvd() {
	return idDvd;
}
public void setIdDvd(String idDvd) {
	this.idDvd = idDvd;
}
public String getDevelopeur() {
	return developeur;
}
public void setDevelopeur(String developeur) {
	this.developeur = developeur;
}

}
