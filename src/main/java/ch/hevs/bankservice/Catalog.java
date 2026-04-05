package ch.hevs.bankservice;

import java.util.List;

import ch.hevs.businessobject.Category;
import ch.hevs.businessobject.Episode;
import ch.hevs.businessobject.Season;
import ch.hevs.businessobject.Show;
import jakarta.ejb.Local;

/*
 * EJB for the users
 */
@Local
public interface Catalog {
	List<Show> getShows();
	List<Category> getCategories();
	Category getCategory(long id);
	List<Season> getSeasons(long showId);
	List<Episode> getEpisodes(long seasonId);
}
