package sn.badaradev.newproject.app;
import sn.badaradev.newproject.interfaces.TransformValeur;
import sn.badaradev.newproject.interfaces.VerifVehicule;
import sn.badaradev.newproject.interfaces.Verifvehicule2;
import sn.badaradev.newproject.model.Chauffeur;
import sn.badaradev.newproject.model.Vehicule;

public class Main {
	public static void main(String[] args) {
		Verifvehicule2<Chauffeur> verif = c -> c.getPermis()== Chauffeur.Permis.A && c.getEtat().toLowerCase().equals("disponible");
		Chauffeur chauffeur1 = new Chauffeur("Youssoupha", "FAYE", Chauffeur.Permis.A, "DISPONIBLE");
		Chauffeur chauffeur2 = new Chauffeur("Mamadou", "DIOP", Chauffeur.Permis.B, "INDISPONIBLE");
		  System.out.println(verif.test(chauffeur1));
		System.out.println(verif.test(chauffeur2));
		
		VerifVehicule verif2 = (c,v) ->{
			if(verif.test(c) && v.getEtat()== Vehicule.EtatVehicule.DISPONIBLE) {
				return true;
			}
			return false;
		};
		Vehicule vehicule1 = new Vehicule("1234AB", "Toyota", Vehicule.TypeVehicule.Lourd, Vehicule.EtatVehicule.DISPONIBLE);
		Vehicule vehicule2 = new Vehicule("5678CD", "Honda", Vehicule.TypeVehicule.Moto, Vehicule.EtatVehicule.EN_PANNE);
		System.out.println(verif2.test(chauffeur1, vehicule1));
		System.out.println(verif2.test(chauffeur1, vehicule2));
		System.out.println(verif2.test(chauffeur2, vehicule1));
		System.out.println(verif2.test(chauffeur2, vehicule2));

		TransformValeur <Chauffeur, Vehicule> transform = (c, v) -> {
			if(verif2.test(c,v)){
				return "Le chauffeur "+c.getPrenom()+" "+c.getNom()+" peut conduire le véhicule "+v.getMarque();
			}else {
				return "Le chauffeur "+c.getPrenom()+" "+c.getNom()+" ne peut pas conduire le véhicule "+v.getMarque();
			}
		};
		System.out.println(transform.transformer(chauffeur1, vehicule1));
		System.out.println(transform.transformer(chauffeur1, vehicule2));
		
}
}