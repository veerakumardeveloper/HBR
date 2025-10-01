package one_to_one;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class fetchById {
	public static void main(String[] args) {
		EntityManager em = Persistence.createEntityManagerFactory("dev").createEntityManager();
		System.out.println("Enter id ");
		pancard p = em.find(pancard.class, new Scanner(System.in).nextInt());
		System.out.println(p.getPno());
		System.out.println(p.getPno());
		System.out.println();
	}

}
