package one_many_many_one_bidirectional;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class song {
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String singer;
	@ManyToOne
	private movie movie;
	public song(int id, String name, String singer, one_many_many_one_bidirectional.movie movie) {
		super();
		this.id = id;
		this.name = name;
		this.singer = singer;
		this.movie = movie;
	}
	public song() {
		super();
	}
	@Override
	public String toString() {
		return "song [id=" + id + ", name=" + name + ", singer=" + singer + ", movie=" + movie + "]";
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
	public String getSinger() {
		return singer;
	}
	public void setSinger(String singer) {
		this.singer = singer;
	}
	public movie getMovie() {
		return movie;
	}
	public void setMovie(movie movie) {
		this.movie = movie;
	}
	

}
