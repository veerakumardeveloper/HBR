package one_to_one;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class insert {
  
	public static void main(String[] args) {
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		   EntityManager em = emf.createEntityManager();
		   
		   person p = new person(0, "vikram", "vikram@gmail", null);
		   EntityTransaction et = em.getTransaction();
	         et.begin();
	         em.persist(p);
	         et.commit();
	         System.out.println(" inserted successfully....");
	}
}
