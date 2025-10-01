package one_many_many_one_bidirectional;

import java.util.ArrayList;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class savemovieAndsongs {
	public static void main(String[] args) {
		
	Scanner sc = new Scanner(System.in)	;
     EntityManager em = Persistence.createEntityManagerFactory("dev").createEntityManager();
     EntityTransaction et = em.getTransaction();
     
     ArrayList<song>songs = new ArrayList<song>();
     
     boolean flag=true;
     
     while(flag) {
    	 
    	 System.out.println("do you want add a song (y/n)");
    	 
    	 char ch = sc.next().charAt(0);
    	 
    	 if(ch=='Y'||ch=='y') {
    		 song s = new song();
    		 System.out.println("Enter song name");
    		 s.setName(sc.next());
    		 System.out.println("Enter singer name");
    		 s.setSinger(sc.next());
    		 
    		 songs.add(s);
    		 
    	 }else {
    		 flag=false;
    	 }
    	 
     }
     movie m = new movie();
     
     System.out.println("Enter movie name");
     
     m.setName(sc.next());
     
     System.out.println("Enter director name");
     m.setDirector(sc.next());
     
     m.setSongs(songs);
     
     for(song s:songs) {
    	 s.setMovie(m);
     }
     et.begin();
     
     em.persist(m);
     
     for(song s :songs) {
    	 em.persist(s);
    	
     }
     et.commit();
	 System.out.println("done");
     
	}

}
