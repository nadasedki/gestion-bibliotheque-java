package entites;


import java.util.List;
//import java.util.UUID;

public class livre extends Ecrit {
private String isbn;



public livre( long nbrElem ,long annee ,String description ,String titre ,String editeur  ,
 List<String> auteurs , String type , long page ,String isbn) {
	super(  nbrElem , annee , description , titre , editeur  ,
			 auteurs ,  type , page );
	this.isbn =  isbn;
}

public livre() {
	// TODO Auto-generated constructor stub
}

public String getIsbn() {
	return isbn;
}

public void setIsbn(String isbn) {
	this.isbn = isbn;
}
@Override
public String toString() {
	return "livre [\n nbrElem=" + getNbrElem() + ",\n annee=" + getAnnee() + ", \n description=" + getDescription() + ",\n titre=" + getTitre()
			+ ",\n editeur=" + getEditeur() + isbn+getIsbn()+"\n auteurs=" + getAuteurs() + ",\n type=" + getType() + ",\n page=" + getPage()+"]";
}

}
