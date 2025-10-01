package hlc;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class test1 {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
		EntityTransaction et = em.getTransaction();
		
		user u = new user(); // transient phase/state;
		
		 u.setName("dhoni");
		 
		 u.setPhone(37834874);
		 
		 u.setPass("123");
		 
		 System.out.println(em.contains(u));
		
		et.begin();
		
		em.persist(u); // persistent state/phase
		
		System.out.println(em.contains(u));
	
		et.commit();
		
		em.detach(u); // detach phase/state
		
		System.out.println(em.contains(u));
	
	}

}
