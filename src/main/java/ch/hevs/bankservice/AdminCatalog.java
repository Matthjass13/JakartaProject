package ch.hevs.bankservice;

import java.util.List;

import ch.hevs.businessobject.Show;
import jakarta.ejb.Local;

/*
 * EJB for the admins
 */
@Local
public interface AdminCatalog {
	void deleteShow(long showId);
	void addShow(Show show);
	public List<String> getHistory();
}