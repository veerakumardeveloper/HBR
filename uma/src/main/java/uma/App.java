package uma;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class App {
	static EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
	 static  EntityManager em = emf.createEntityManager();
	 static Scanner sc = new Scanner(System.in);
	 public static void main(String[] args) {
		 
		 while(true) {
			 System.out.println("select option");
			 System.out.println("press 1 for login");
			 System.out.println("press 2 for create Account");
			 System.out.println("press 3 for delete account");
			 System.out.println("press 4 for ");
		 }
		
	}

}
