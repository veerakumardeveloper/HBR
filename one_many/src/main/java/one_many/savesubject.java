package one_many;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class savesubject {
	public static void main(String[] args) {
		
	EntityManager em = Persistence.createEntityManagerFactory("dev").createEntityManager();
	   EntityTransaction et= em.getTransaction();
		
	    subject s = new subject();
	    
	    s.setName("java");
	    s.setSem(3);
	    s.setBranch("cse");
	   et.begin();
	   subject dbs=em.merge(s);
	   et.commit();
	   System.out.println(dbs);
	   System.out.println("Done");
	}

}
