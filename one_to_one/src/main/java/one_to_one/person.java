package one_to_one;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToOne;


@Entity
public class person {
	@Id
	@GeneratedValue
    private int pid;
    private String name;
    private String email;
    @OneToOne
    private String pno;
    
   public person(){
    	
    }

public person(int pid, String name, String email, String pno) {
	
	this.pid = pid;
	this.name = name;
	this.email = email;
	this.pno = pno;
}

public int getPid() {
	return pid;
}

public void setPid(int pid) {
	this.pid = pid;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public String getEmail() {
	return email;
}

public void setEmail(String email) {
	this.email = email;
}

public String getPno() {
	return pno;
}

public void setPno(String pno) {
	this.pno = pno;
}

   
}
