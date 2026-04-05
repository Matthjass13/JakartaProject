package ch.hevs.businessobject;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Category {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE)
	private Long id;
	private String name;
	
	// relations
	@ManyToMany(mappedBy = "categories")
	private List<Show> shows;

	// getters
	public Long getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public List<Show> getShows() {
		return shows;
	}
	
	// setters
	public void setId(Long id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setShows(List<Show> shows) {
		this.shows = shows;
	}
	
	// helper method
	public void addShow(Show s) { 
		if (shows == null) {
    		this.shows = new ArrayList<>();
    		shows.add(s);
    	} else {
    		shows.add(s);
    	} 
	}
	
	// constructors
	public Category() {
		this.shows = new ArrayList<Show>();
	}
	public Category(String name) {
		this.name = name;
		this.shows = new ArrayList<Show>();
	}
	
}