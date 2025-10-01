package one_to_one;

import javax.persistence.Entity;

@Entity
public class pancard {
      private int id;
      private String pin;
      private String pno;
      
     public pancard(){
    	  
      }

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getPin() {
		return pin;
	}

	public void setPin(String pin) {
		this.pin = pin;
	}

	public String getPno() {
		return pno;
	}

	public void setPno(String pno) {
		this.pno = pno;
	}

	public pancard(int id, String pin, String pno) {
		super();
		this.id = id;
		this.pin = pin;
		this.pno = pno;
	}
     
      
      
}
