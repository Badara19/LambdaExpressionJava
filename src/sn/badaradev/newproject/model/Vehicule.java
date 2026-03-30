package sn.badaradev.newproject.model;


public class Vehicule {
	
	public enum TypeVehicule{
		Lourd,Leger,Moto
		
	}
	public enum EtatVehicule {
	  
	    EN_PANNE,
	    DISPONIBLE
	}
	
	private String immatriculation;
	private  String marque;
	private  TypeVehicule type;
	protected EtatVehicule etat;
	
	public Vehicule(String immatriculation,String marque,TypeVehicule type,EtatVehicule etat) {
		this.immatriculation=immatriculation;
		this.etat=etat;
		this.marque=marque;
		this.type=type;
	}

	public String getImmatriculation() {
		return immatriculation;
	}

	public void setImmatriculation(String immatriculation) {
		this.immatriculation = immatriculation;
	}

	public String getMarque() {
		return marque;
	}

	public void setMarque(String marque) {
		this.marque = marque;
	}

	public TypeVehicule getType() {
		return type;
	}

	public void setType(TypeVehicule type) {
		this.type = type;
	}

	public EtatVehicule getEtat() {
		return etat;
	}

	public void setEtat(EtatVehicule etat) {
		this.etat = etat;
	}
	
		
}



