package sn.badaradev.newproject.model;


public class Chauffeur {
	public enum Permis{
		A,B
	}
	private String prenom; 
	private String nom;
	private Permis permis;
	private String etat;
	
	public Chauffeur(String prenom,String nom, Permis permis, String etat) {
		this.prenom=prenom;
		this.nom=nom;
		this.permis=permis;
		this.etat=etat;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public Permis getPermis() {
		return permis;
	}

	public void setPermis(Permis permis) {
		this.permis = permis;
	}

	public String getEtat() {
		return etat;
	}

	public void setEtat(String etat) {
		this.etat = etat;
	}
	
	
	
}
