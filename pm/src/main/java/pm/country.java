package pm;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class country {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	
	private int id;
	private String name;
	private String capital;
	@OneToOne
	private president president;
	public country() {
		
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
	public String getCapital() {
		return capital;
	}
	public void setCapital(String capital) {
		this.capital = capital;
	}
	public president getPresident() {
		return president;
	}
	public void setPresident(president president) {
		this.president = president;
	}
	public country(int id, String name, String capital, pm.president president) {
		
		this.id = id;
		this.name = name;
		this.capital = capital;
		this.president = president;
	}

}
