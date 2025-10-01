package one_many;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class mapmoduletosub {
	public static void main(String[] args) {
		
		EntityManager em = Persistence.createEntityManagerFactory("dev").createEntityManager();
	   EntityTransaction et = em.getTransaction();
	   
	   int m1=1;
	   int m2=2;
	   int m3=3;
	   int m4=4;
	   int m5=5;
	   
	   int s1=1;
	   
	   module module1 = em.find(module.class, m1);
	   module module2 = em.find(module.class, m2);
	   module module3 = em.find(module.class, m3);
	   module module4 = em.find(module.class, m4);
	   module module5 = em.find(module.class, m5);
	   
	   
	   subject sub1 = em.find(subject.class, s1);
	    
	     List<module>modules = new ArrayList<module>();
	     
	     modules.add(module1);
	     modules.add(module2);
	     modules.add(module3);
	     modules.add(module4);
	     modules.add(module5);
	     
	     sub1.setModules(modules);
	     
	     
	   
	   et.begin();
	   
	   em.merge(sub1);
	   
	   et.commit();
	   System.out.println("done...");
	   

}
}