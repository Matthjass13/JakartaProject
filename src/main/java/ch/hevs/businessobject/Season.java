package ch.hevs.businessobject;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Season {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE)
	private Long id;
	private int nbSeason; // Number of the season in the show (for example, season 3)
	private int publicationYear;
	
	// relations
	@ManyToOne(cascade=CascadeType.ALL)
	private Show show;
	@OneToMany(cascade=CascadeType.ALL)
	private List<Episode> episodes;
	
	// getters
	public Long getId() {
		return id;
	}
	public int getNbSeason() {
		return nbSeason;
	}
	public int getPublicationYear() {
		return publicationYear;
	}
	public List<Episode> getEpisodes() {
		return episodes;
	}
	public Show getShow() {
		return show;
	}
	
	// setters
	public void setId(Long id) {
		this.id = id;
	}
	public void setNbSeason(int nbSeason) {
		this.nbSeason = nbSeason;
	}
	public void setPublicationYear(int publicationYear) {
		this.publicationYear = publicationYear;
	}
	public void setEpisodes(List<Episode> episodes) {
		this.episodes = episodes;
	}
	public void setShow(Show show) {
		this.show = show;
	}
	
	// helper method
	public void addEpisode(Episode e) { 
		episodes.add(e); 
		e.setSeason(this);
	} 
	
	// constructors
	public Season() {
		this.episodes = new ArrayList<>();
	}
	
	public Season(int nbSeason, int publicationYear) {
		this.episodes = new ArrayList<Episode>();
		this.nbSeason = nbSeason;
		this.publicationYear = publicationYear;
	}
	
}