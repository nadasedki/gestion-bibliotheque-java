package entites;
import java.util.List;
import java.util.ArrayList;
public   class Ecrit extends ObjBiblio {
	
	
	
	
private List<String> auteurs =new ArrayList<>();
private String type ;
private long page ;
public Ecrit() {
	
}



public Ecrit(long nbrElem,long annee, String description, String titre, String editeur, List<String> auteurs,
		String type, long page) {
	super(nbrElem, annee, description, titre, editeur);
	this.setAuteurs(auteurs);
	this.setType(type);
	this.setPage(page);
}
public List<String> getAuteurs() {
	return auteurs;
}
public void setAuteurs(List<String> auteurs) {
	this.auteurs = auteurs;
}
public String getType() {
	return type;
}
public void setType(String type) {
	this.type = type;
}
public long getPage() {
	return page;
}
public void setPage(long page) {
	this.page = page;
}




}
