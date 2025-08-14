package entites;

import java.util.List;

public class Magazine extends Ecrit{
private String idM ;//identifiant de magazine 

public Magazine(long nbrElem ,long annee ,String description ,String titre ,String editeur  ,
		 List<String> auteurs , String type , long page ,String idm) {
	super( nbrElem , annee , description , titre ,editeur  ,
			 auteurs ,  type ,  page );
	this.setIdM(idm);
}

public Magazine() {
	// TODO Auto-generated constructor stub
}

public String getIdM() {
	return idM;
}

public void setIdM(String idM) {
	this.idM = idM;
}




}
