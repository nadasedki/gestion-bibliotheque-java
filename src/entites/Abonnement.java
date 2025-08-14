package entites;

//import java.util.Date;

//import java.util.Date;
public class Abonnement {
private String cin;
private String date_debut;
private String date_fin;
private String premium;
private long nbr_emprunte;
@Override
public String toString() {
	return "Abonnement [cin=" + cin + ", date_debut=" + date_debut + ", date_fin=" + date_fin + ", premium=" + premium
			+"\n nbr_emprunte=" + nbr_emprunte+ "]";
}
public Abonnement( String cin, String strDatedeb, String strDatefin, String premium,long nbr_emprunte) {
	super();
	this.cin = cin;
	this.date_debut = strDatedeb;
	this.date_fin = strDatefin;
	this.premium = premium;
	this.nbr_emprunte = nbr_emprunte;
}
public Abonnement() {
	// TODO Auto-generated constructor stub
}

public String getDate_debut() {
	return date_debut;
}
public void setDate_debut(String date_debut) {
	this.date_debut = date_debut;
}
public String getDate_fin() {
	return date_fin;
}
public void setDate_fin(String date_fin) {
	this.date_fin = date_fin;
}
public String getCin() {
	return cin;
}
public void setCin(String cin) {
	this.cin = cin;
}

public String getPremium() {
	return premium;
}
public void setPremium(String string) {
	this.premium = string;
}
public long getNbr_emprunte() {
	return nbr_emprunte;
}
public void setNbr_emprunte(long nbr_emprunte) {
	this.nbr_emprunte = nbr_emprunte;
}


}
