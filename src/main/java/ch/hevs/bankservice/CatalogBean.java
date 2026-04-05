package ch.hevs.bankservice;

import java.util.List;

import ch.hevs.businessobject.Category;
import ch.hevs.businessobject.Episode;
import ch.hevs.businessobject.Season;
import ch.hevs.businessobject.Show;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.PersistenceContextType;

@Stateless
public class CatalogBean implements Catalog {
	
	@PersistenceContext(unitName = "bankPU", type=PersistenceContextType.TRANSACTION)
	private EntityManager em;
	
	@Override
	public List<Show> getShows() {
	    return em.createQuery(
	        "SELECT DISTINCT s FROM Show s LEFT JOIN FETCH s.categories", Show.class
	    ).getResultList();
	}

	@Override
	public List<Category> getCategories() {
		return em.createQuery("FROM Category").getResultList();
	}
	
	@Override
	public Category getCategory(long id) {
		return em.createQuery("SELECT c FROM Category c WHERE c.id = :id", Category.class)
	             .setParameter("id", id)
	             .getSingleResult();
	}
	
	@Override
	public List<Season> getSeasons(long showId) {
		return (List<Season>) em.createQuery("SELECT s FROM Season s WHERE s.show.id = :showId").setParameter("showId", showId).getResultList();
	}

	@Override
	public List<Episode> getEpisodes(long seasonId) {
		return (List<Episode>) em.createQuery("SELECT e FROM Episode e WHERE e.season.id = :seasonId").setParameter("seasonId", seasonId).getResultList();
	}
	
}