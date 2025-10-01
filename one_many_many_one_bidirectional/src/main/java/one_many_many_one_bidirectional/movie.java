package one_many_many_one_bidirectional;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class movie {
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String director;
	@OneToMany
    private List <song> songs;
	public movie(int id, String name, String director, List<song> songs) {
		super();
		this.id = id;
		this.name = name;
		this.director = director;
		this.songs = songs;
	}
	public movie() {
		super();
	}
	@Override
	public String toString() {
		return "movie [id=" + id + ", name=" + name + ", director=" + director + ", songs=" + songs + "]";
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
	public String getDirector() {
		return director;
	}
	public void setDirector(String director) {
		this.director = director;
	}
	public List<song> getSongs() {
		return songs;
	}
	public void setSongs(List<song> songs) {
		this.songs = songs;
	}
     
     
     
}
