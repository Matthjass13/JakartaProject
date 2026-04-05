package ch.hevs.businessobject;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;

@Entity
public class Show {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE)
	private Long id;
	private String name;
	private String imageLink;
	private int publicationYear;
	private int minimalAge;
	
	// relations
	@ManyToMany(cascade=CascadeType.PERSIST)
	private List<Category> categories;
	@OneToMany(mappedBy="show", cascade=CascadeType.ALL)
	private List<Season> seasons;

	// getters
	public Long getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getImageLink() {
		return imageLink;
	}
	public int getPublicationYear() {
		return publicationYear;
	}
	public int getMinimalAge() {
		return minimalAge;
	}
	public List<Category> getCategories() {
		return categories;
	}
	public List<Season> getSeasons() {
		return seasons;
	}
	
	// setters
	public void setId(Long id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setImageLink(String imageLink) {
		this.imageLink = imageLink;
	}
	public void setPublicationYear(int publicationYear) {
		this.publicationYear = publicationYear;
	}
	public void setMinimalAge(int minimalAge) {
		this.minimalAge = minimalAge;
	}
	public void setCategories(List<Category> categories) {
		this.categories = categories;
	}
	public void setSeasons(List<Season> seasons) {
		this.seasons = seasons;
	}
	
	// helper methods
	public void addCategory(Category c) { 
		categories.add(c);
		c.addShow(this);
	} 
	public void addSeason(Season s) {
		if (seasons == null) {
    		this.seasons = new ArrayList<>();
    		seasons.add(s);
    	} else {
    		seasons.add(s);
    	} 
	} 
		
	// constructors
	public Show() {
		this.categories = new ArrayList<Category>();
	    this.seasons = new ArrayList<>();
	}
	public Show(String name, String imageLink, int publicationYear, int minimalAge) {
		this.categories = new ArrayList<Category>();
		this.seasons = new ArrayList<Season>();
		this.name = name;
		this.imageLink = imageLink;
		this.publicationYear = publicationYear;
		this.minimalAge = minimalAge;
	}
	
	public String getCategoryNames() {
	    if (categories == null || categories.isEmpty()) {
	        return "-";
	    }
	    return categories.stream()
	                     .map(Category::getName)
	                     .collect(Collectors.joining(", "));
	}
	
}