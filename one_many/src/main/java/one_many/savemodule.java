package one_many;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class savemodule {
	public static void main(String[] args) {
		
  EntityManager em = Persistence.createEntityManagerFactory("dev").createEntityManager();
  
  
  EntityTransaction et = em.getTransaction();
  
      module m = new module();
      
      m.setName("collection");
      
      et.begin();
      module db=em.merge(m);
      et.commit();
      System.out.println(db);
      System.out.println("done");
	}

}
