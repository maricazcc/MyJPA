package it.maricazocco.jpa;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class MyJPA {

	public static void main(String[] args) {
		// Crea e gestisce più istanze di EntityManager
		EntityManagerFactory myEntityManagerFactory = Persistence.createEntityManagerFactory("MyJPA");
		// Gestisce le operazioni di persistenza sulle entità
		EntityManager myEntityManager  = myEntityManagerFactory.createEntityManager();
		//Ottiene un'stanza di Transaction
		EntityTransaction myEntityTransaction = myEntityManager.getTransaction();
		
		/* Entity lifecycle	 
		// 0. L’oggetto è transient/new
		MyUser myUser = new MyUser("Gigi", "Beige", 44);		
		// Inizia la transazione
		myEntityTransaction.begin();
		// 1. L’oggetto è reso persistente, managed
		myEntityManager.persist(myUser);
		// Eventuali modifiche all'istanza sono note all'EntityManager e applicate al successivo commit
		myUser.setNome("Gigio");
		// 2. Esegue il commit: le modifiche sono sincronizzate con il database
		myEntityTransaction.commit();*/	
		
		/* Detached 
		// 0. L’oggetto è transient/new
		MyUser myUser = new MyUser("Mara", "Blu", 44);		
		// Inizia la transazione
		myEntityTransaction.begin();
		// 1. L’oggetto è reso persistente, managed
		myEntityManager.persist(myUser);
		// 2. L’oggetto è detached: non più nel Persistence Context
		myEntityManager.detach(myUser);			
		// Eventuali modifiche all'istanza NON sono note all'EntityManager e NON vengono applicate al successivo commit
		myUser.setNome("Maria");		
		// Poiché detached, l'entità (con le sue modifiche) non viene salvata nel DB		
		myEntityTransaction.commit();*/
		
		/* Merged 
		MyUser myUser = new MyUser("Bea", "Red", 44);		
		// Inizia la transazione
		myEntityTransaction.begin();
		// 1. L’oggetto è reso persistente, managed
		myEntityManager.persist(myUser);
		// 2. L’oggetto è detached: non più nel Persistence Context
		myEntityManager.detach(myUser);	
		// Modifica l'istanza
		myUser.setNome("Beba");
		// 3. Merged: di nuovo managed
		myEntityManager.merge(myUser);	
		myEntityTransaction.commit();*/
		
		MyJPQL myJPQL = new MyJPQL();
		myJPQL.myJPQL(); 
 		
	}

}
