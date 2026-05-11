package tp_java;

public class CompteBancaire {
   private int numero;
   private String titulaire;
   private double solde;
   private  double decouvertAutorise;
   private static  int nbComptes=0;
   private static double tauxinteretAnnuel=0.03;
   private static int compteur=1;
   
   public CompteBancaire() {
	   this.numero=compteur++;
	   this.titulaire="inconnue";
	   this.solde=0.0;
	   this.decouvertAutorise=0.0;
	   nbComptes++;
	    
   }
   public CompteBancaire(String titulaire,double solde,double decouvertAutorise) {
	      this.numero=compteur++;
	      if(titulaire!=null && titulaire.length()>0) {
	    	  this.titulaire= titulaire;
	      }else {
	    	  this.titulaire="inconnue";
	      }
	    
	      this.solde=solde;
	      if(decouvertAutorise>=0) {
	      this.decouvertAutorise=decouvertAutorise;
	      }else {
	    	  this.decouvertAutorise=0;
	      }
	      nbComptes++;
   }
   
   public void afficher() {
	   System.out.println("compte numero:"+numero);
	   System.out.println("Titulaire:"+titulaire);
	   System.out.println("Solde:"+solde+"MAD");
	   System.out.println("Decouvert autorisé:"+decouvertAutorise+"MAD");
	   System.out.println(                 );
	   
   }
   public void deposer(double montant) {
	   if(montant>0) {
		   solde+=montant;
	   }else {
			   System.out.println("Montant de depot invalide");
		   }
	   }
   public void retirer(double montant) {
	   if(montant>0 && montant<solde+decouvertAutorise) {
	    	  solde-=montant;
	    }else {
	    	  System.out.println("Retrait refusé");
	    	 
	     }
	   
   }
   public void virementVers(CompteBancaire autre,double montant) {
	   if(autre!=null &&montant>0&& montant<solde+decouvertAutorise) {
		   retirer(montant);
		   autre.deposer(montant);
		   
	 } else {
		 System.out.println("Virement impossible.");
	   }
	   
   }
   public double calculerSoldeAvecInterets() {
	   return solde*(1+tauxinteretAnnuel);
	   
   }
   public double calculerSoldeAvecInterets(double bonus) {
	   return solde*(1+tauxinteretAnnuel+bonus);
   }
   public static int getNbComptes() {
	   return nbComptes;
	   
   }
   public static  double getTauxInteretAnnuel() {
	   return tauxinteretAnnuel;
   }
   
   
}
