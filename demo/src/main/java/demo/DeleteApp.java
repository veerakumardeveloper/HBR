package demo;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class DeleteApp {
	public static void main(String[] args) {
		 EntityManagerFactory emf =Persistence.createEntityManagerFactory("dev");
		 
		 EntityManager em = emf.createEntityManager();
		 
		 System.out.println("Enter the id ");
		 
		 int id = new Scanner(System.in).nextInt();
		 
		 student s = em.find(student.class, 101);
		 
		 if(s!=null) {
			 EntityTransaction et = em.getTransaction();
			 
			 et.begin();
			 
			 em.remove(id);
			 
			 et.commit();
			 
			 
		 }else {
			 System.out.println("invalid id");
		 }
		 
		 
	}

}
