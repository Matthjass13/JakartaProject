package ch.hevs.bankservice;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import ch.hevs.businessobject.Show;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.ejb.PostActivate;
import jakarta.ejb.PrePassivate;
import jakarta.ejb.Stateful;
import jakarta.ejb.TransactionAttribute;
import jakarta.ejb.TransactionAttributeType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PersistenceContextType;

@Stateful
public class AdminCatalogBean implements AdminCatalog {
	
	@PersistenceContext(unitName = "bankPU", type=PersistenceContextType.TRANSACTION)
	private EntityManager em;

	private List<String> history;

	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public void deleteShow(long showId) {
	    try {
	        Show show = em.find(Show.class, showId);
	        if (show != null) {
	            em.remove(show);
	            System.out.println("Show successfully deleted!");
	            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd 'at' HH:mm:ss");
	            history.add("Deletion of show " + show.getName() + " on " 
	                        + ZonedDateTime.now(ZoneId.of("Europe/Zurich")).format(formatter));
	        } else {
	            System.out.println("No show with this id");
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
		

	@Override
	@TransactionAttribute(TransactionAttributeType.REQUIRED)
	public void addShow(Show show) {
		em.merge(show);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd 'at' HH:mm:ss");
        history.add("Add the new show " + show.getName() + " on " 
                    + ZonedDateTime.now(ZoneId.of("Europe/Zurich")).format(formatter));
	}
	
	public List<String> getHistory() {
		return history;
	}
	
	@PostConstruct
	public void init() {
		history = new ArrayList<String>();
		System.out.println("History initialized");
	}

	@PreDestroy
	public void end() {
		System.out.println("Destruction");
	}

	@PrePassivate
	public void beforePassivation() {
		System.out.println("Before Passivation");
	}

	@PostActivate
	public void afterPassivation() {
		System.out.println("After Passivation");
	}
	
}