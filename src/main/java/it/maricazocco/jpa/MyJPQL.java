package it.maricazocco.jpa;

import java.util.List;

import jakarta.persistence.Persistence;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

/* JPQL
Simile a SQL ma strettamente legato al modello di oggetti definito dal paradigma OOP.
Gli elementi a cui si fa riferimento nelle istruzioni in JPQL sono classi e proprietà, 
invece di tabelle e colonne: JPQL restituisce entità mentre SQL restituisce record.

È lo strato ORM che si occupa della traduzione automatica delle istruzioni in formato SQL standard, 
utilizzando i metadati forniti dalle annotazioni JPA.
Permette di astrarre le logiche di manipolazione delle entities dalla struttura del DB sottostante.
*/

public class MyJPQL {
	
	public void myJPQL() {
		EntityManagerFactory myEntityManagerFactory = Persistence.createEntityManagerFactory("MyJPA");
		EntityManager myEntityManager  = myEntityManagerFactory.createEntityManager();
		EntityTransaction myEntityTransaction = myEntityManager.getTransaction();
		
		/* Select
		try {
			System.out.println("\nJPQL - Select");			
			String mySelect = "SELECT u FROM MyUser u WHERE u.eta BETWEEN 31 AND 45 ORDER BY u.eta DESC";
			// createQuery(): crea istanza di Query per l'esecuzione di istruzioni JPQL			
			// getResultList() restituisce una lista di oggetti
			List<MyUser> myUsers = myEntityManager.createQuery(mySelect, MyUser.class).getResultList();	
			myUsers.forEach(user -> System.out.println(user.getNome()));
		} catch(Exception e) {
			System.out.println("Errore: " + e);
		} finally {
			myEntityManager.close();
		}*/
	 	
		
		/* Update 
		try {
			System.out.println("\nJPQL - Update");			
			String myUpdate = "UPDATE MyUser u SET u.nome = :newNome WHERE u.nome = :oldNome";
			Query myQuery = myEntityManager.createQuery(myUpdate);
			myEntityTransaction.begin();
			// Setter analogo a quello di JDBC ma non tipizzato e quindi unico per tutti i tipi
			myQuery.setParameter("newNome", "Luca");
			myQuery.setParameter("oldNome", "Gigio");
			int myUpdatedEntities = myQuery.executeUpdate();
			myEntityTransaction.commit();
			System.out.println("Entità aggiornate: " + myUpdatedEntities);
		} catch(Exception e) {
			System.out.println("Errore: " + e);
		} finally {
			myEntityManager.close();
		}*/
		
		
		/* Delete 
		try {
			System.out.println("\nJPQL - Delete");			
			String myDelete = "DELETE MyUser u WHERE u.cognome = :cognome";
			Query myQuery = myEntityManager.createQuery(myDelete);
			myEntityTransaction.begin();
			myQuery.setParameter("cognome", "Blu");
			int myDeletedEntities = myQuery.executeUpdate();
			myEntityTransaction.commit();
			System.out.println("Entità eliminate: " + myDeletedEntities);
		} catch(Exception e) {
			System.out.println("Errore: " + e);
		} finally {
			myEntityManager.close();
		}*/
		
		
		/* Insert
		JPQL consente di utilizzare SELECT, UPDATE e DELETE
		Per l'INSERT occorre utilizzare SQL  
		try {
			System.out.println("\nSQL - Insert ");			
			String myInsert = "INSERT INTO MyUser (nome, cognome, eta) VALUES(:nome, :cognome, :eta)";
			// createNativeQuery(): metodo previsto per la sintassi SQL
			Query myQuery = myEntityManager.createNativeQuery(myInsert);
			myEntityTransaction.begin();
			myQuery.setParameter("nome", "Alice");
			myQuery.setParameter("cognome", "Neri");
			myQuery.setParameter("eta", 33);			
			myQuery.executeUpdate();
			myEntityTransaction.commit();
		} catch(Exception e) {
			System.out.println("Errore: " + e);
		} finally {
			myEntityManager.close();
		}*/
		
		
		/* NamedQuery (definita con apposita annotazione sull'entità)
		- Migliora la riusabilità delle query
		- Facilita il mantenimento del codice
		- Incrementa le performance dell'applicazione		
		
		try {
			System.out.println("\nNamedQuery");
			Query myNamedQuery = myEntityManager.createNamedQuery("myUserByEta", MyUser.class)
			.setParameter("myMin", 35)
			.setParameter("myMax", 44);		
			@SuppressWarnings("unchecked")
			List<MyUser> myUsers = myNamedQuery.getResultList();			
			myUsers.forEach(user -> System.out.println(user));
		} catch(Exception e) {
			System.out.println("Errore: " + e);
		} finally {
			myEntityManager.close();
		}*/	
		
		// Chiude risorse
		myEntityManager.close();
		myEntityManagerFactory.close();
	}

}