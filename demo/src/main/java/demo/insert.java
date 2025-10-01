package demo;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class insert {
   public static void main(String[] args) {
	
	   EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	       EntityManager em = emf.createEntityManager();
	        student s = new student();
	        
	        s.setId(101);
	        s.setName("veera");
	        s.setEmail("veera@gmail.com");
	        s.setPhone(86868585);
	         EntityTransaction et = em.getTransaction();
	         et.begin();
	         em.persist(s);
	         et.commit();
	         System.out.println(" inserted successfully....");
}
	
	
	
}
