package tp_java;

public class TestBanque {

      public  static void main(String[]args) {
		Banque banque=new Banque ("MarocBank",1500);
		CompteBancaire c1=new CompteBancaire("Hasna",1000,500);
		CompteBancaire c2=new CompteBancaire("Bahim",1000,200);
		CompteBancaire c3=new CompteBancaire("Saida",6000,300);
        
		banque.ajoutercompte(c1);
		banque.ajoutercompte(c2);
		banque.ajoutercompte(c3);
		c1.deposer(700);
		c1.retirer(500);
		c2.virementVers(c3, 400);
		banque.afficherTous();
		System.out.println("solde avec intéret :"+c2.calculerSoldeAvecInterets());
		System.out.println("solde avec bonus;"+c2.calculerSoldeAvecInterets(0.15));
		 
		System.out.println("Nombre total de comptes :"+CompteBancaire.getNbComptes());
		System.out.println("Taux d'intéret annuel:"+CompteBancaire.getTauxInteretAnnuel());
		
		
	}
}
