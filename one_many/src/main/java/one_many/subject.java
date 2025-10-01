package one_many;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class subject {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private int id;
   private String name;
   private int sem;
   private String branch;
   @OneToMany
private List < module> modules;
   
   
public List<module> getModules() {
	return modules;
}
public void setModules(List<module> modules) {
	this.modules = modules;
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
public int getSem() {
	return sem;
}
public void setSem(int sem) {
	this.sem = sem;
}
public String getBranch() {
	return branch;
}
public void setBranch(String branch) {
	this.branch = branch;
}
@Override
public String toString() {
	return "subject [id=" + id + ", name=" + name + ", sem=" + sem + ", branch=" + branch + ", modules=" + modules
			+ "]";
}

   
}
