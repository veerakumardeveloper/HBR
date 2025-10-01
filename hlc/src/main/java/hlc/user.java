package hlc;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
@Entity
public class user {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private  int id;
	private String name;
	private long phone;
	private String pass;
	
	@Override
	public String toString() {
		return "user [id=" + id + ", name=" + name + ", phone=" + phone + ", pass=" + pass + "]";
	}
	public user(int id, String name, long phone, String pass) {
		super();
		this.id = id;
		this.name = name;
		this.phone = phone;
		this.pass = pass;
	}
	public user() {
		super();
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getPhone() {
		return phone;
	}
	public void setPhone(long phone) {
		this.phone = phone;
	}
	public String getPass() {
		return pass;
	}
	public void setPass(String pass) {
		this.pass = pass;
	}
	

}
