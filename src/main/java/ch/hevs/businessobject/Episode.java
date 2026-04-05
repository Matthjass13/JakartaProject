package ch.hevs.businessobject;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Episode {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE)
	private Long id;
	private String name;
	private int duration; // in minutes
	private int publicationYear;
	private String description;
	
	// relations
	@ManyToOne(cascade=CascadeType.ALL)
	private Season season;

	// getters
	public Long getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public int getDuration() {
		return duration;
	}
	public int getPublicationYear() {
		return publicationYear;
	}
	public String getDescription() {
		return description;
	}
	public Season getSeason() {
		return season;
	}
	
	// setters
	public void setId(Long id) {
		this.id = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setDuration(int duration) {
		this.duration = duration;
	}
	public void setPublicationYear(int publicationYear) {
		this.publicationYear = publicationYear;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public void setSeason(Season season) {
		this.season = season;
	}
	
	// constructors
	public Episode() {
	}
	public Episode(String name, int duration, int publicationYear, String description) {
		this.name = name;
		this.duration = duration;
		this.publicationYear = publicationYear;
		this.description = description;
	}
	
}