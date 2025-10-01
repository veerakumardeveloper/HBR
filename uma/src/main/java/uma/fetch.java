package uma;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class fetch {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em1 = emf.createEntityManager();
		EntityManager em2 = emf.createEntityManager();
		EntityManager em3 = emf.createEntityManager();
		
		user u1=em1.find(user.class, 1);
		user u2=em2.find(user.class, 1);
		user u3=em3.find(user.class, 1);
	
	}

}
