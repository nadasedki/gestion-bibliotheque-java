package entites;

public abstract  class ObjBiblio {
  private long nbrElem ;
  private long annee ;
  private String description ;
  private String titre ;
  private String editeur  ;
  
  
  public ObjBiblio()
    {}
  
 
public ObjBiblio(long nbrElem, long annee, String description, String titre, String editeur) {
	super();
	this.nbrElem = nbrElem;
	this.annee = annee;
	this.description = description;
	this.titre = titre;
	this.editeur = editeur;
}
public long getNbrElem() {
	return nbrElem;
}
public void setNbrElem(long l) {
	this.nbrElem = l;
}
public long getAnnee() {
	return annee;
}
public void setAnnee(long annee) {
	this.annee = annee;
}
public String getDescription() {
	return description;
}
public void setDescription(String description) {
	this.description = description;
}
public String getTitre() {
	return titre;
}
public void setTitre(String titre) {
	this.titre = titre;
}
public String getEditeur() {
	return editeur;
}
public void setEditeur(String editeur) {
	this.editeur = editeur;
}

  
}
