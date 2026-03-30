package sn.badaradev.newproject.interfaces;
import sn.badaradev.newproject.model.Chauffeur;
import sn.badaradev.newproject.model.Vehicule;

@FunctionalInterface
public interface VerifVehicule {
	boolean test (Chauffeur object1, Vehicule object2);
	
}

//contact@youssouphafaye.sn//