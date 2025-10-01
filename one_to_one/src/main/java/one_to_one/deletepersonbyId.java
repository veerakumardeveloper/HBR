package one_to_one;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class deletepersonbyId {
	public static void main(String[] args) {
		EntityManager em = Persistence.createEntityManagerFactory("dev").createEntityManager();
		
		EntityTransaction et = em.getTransaction();
		
		int pcid =1;
		
		pancard pc = em.find(pancard.class, pcid);
		
		Query q = em.createQuery("from person");
		
		 List<person> pl = q.getResultList();
		 
		 for(person p:pl) {
			
			 if(p.get)
			 
		 }
	}

}
