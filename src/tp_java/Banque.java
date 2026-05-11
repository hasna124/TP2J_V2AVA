package tp_java;

public class Banque {
    protected String nom;
    protected  CompteBancaire[]comptes;
    protected  int nbActuels;
    public Banque (String nom,int capacitemax) {
    	this.nom=nom;
        this.comptes=new CompteBancaire[capacitemax];
        this.nbActuels=0;
    }

    public void ajoutercompte(CompteBancaire c) {
    	if(nbActuels<comptes.length) {
    	 comptes[nbActuels]=c;
    	 nbActuels++;
    	}else {
    		System.out.println("impossible d'ajouter");
    	}
    	
    }
    public void afficherTous() {
    	for( int i=0;i<nbActuels;i++) {
    		comptes[i].afficher();
    	}
    }
    	
    
}
