package ch.hevs.managedbeans;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.naming.InitialContext;
import javax.naming.NamingException;

import ch.hevs.bankservice.AdminCatalog;
import ch.hevs.bankservice.Catalog;
import ch.hevs.businessobject.Category;
import ch.hevs.businessobject.Episode;
import ch.hevs.businessobject.Season;
import ch.hevs.businessobject.Show;
import jakarta.annotation.ManagedBean;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.model.SelectItem;
import jakarta.inject.Named;

@ManagedBean
@SessionScoped
@Named("showBean")
public class ShowBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private Catalog catalog;
	private AdminCatalog adminCatalog;
	
	// User stuff
	private String searchText;
	private List<Show> shows;
	private List<String> showNames;
	private List<String> showImageLinks;
	private List<Category> categories;
	private List<String> categoryNames;
	private String selectedCategory;
	
	// Admin stuff
	private List<Long> selectedCategoryIds;
	private Show newShow = new Show();
	private Show selectedShow;
	private List<String> history;
	
	// Getters & setters
	// Getters & setters
	
	

	
	public Catalog getCatalog() {
		return catalog;
	}

	public void setCatalog(Catalog catalog) {
		this.catalog = catalog;
	}

	public AdminCatalog getAdminCatalog() {
		return adminCatalog;
	}

	public void setAdminCatalog(AdminCatalog adminCatalog) {
		this.adminCatalog = adminCatalog;
	}

	public String getSearchText() {
		return searchText;
	}

	public void setSearchText(String searchText) {
		this.searchText = searchText;
	}

	public List<Show> getShows() {
		return shows;
	}

	public void setShows(List<Show> shows) {
		this.shows = shows;
	}

	public List<String> getShowNames() {
		return showNames;
	}

	public void setShowNames(List<String> showNames) {
		this.showNames = showNames;
	}

	public List<String> getShowImageLinks() {
		return showImageLinks;
	}

	public void setShowImageLinks(List<String> showImageLinks) {
		this.showImageLinks = showImageLinks;
	}

	public List<Category> getCategories() {
		return categories;
	}

	public void setCategories(List<Category> categories) {
		this.categories = categories;
	}

	public List<String> getCategoryNames() {
		return categoryNames;
	}

	public void setCategoryNames(List<String> categoryNames) {
		this.categoryNames = categoryNames;
	}

	public String getSelectedCategory() {
		return selectedCategory;
	}

	public void setSelectedCategory(String selectedCategory) {
		this.selectedCategory = selectedCategory;
	}

	public List<Long> getSelectedCategoryIds() {
		return selectedCategoryIds;
	}

	public void setSelectedCategoryIds(List<Long> selectedCategoryIds) {
		this.selectedCategoryIds = selectedCategoryIds;
	}

	public Show getNewShow() {
		return newShow;
	}

	public void setNewShow(Show newShow) {
		this.newShow = newShow;
	}

	public Show getSelectedShow() {
		return selectedShow;
	}

	public void setSelectedShow(Show selectedShow) {
		this.selectedShow = selectedShow;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public void setHistory(List<String> history) {
		this.history = history;
	}
	

	@PostConstruct
    public void initialize() throws NamingException {
    	
    	// use JNDI to inject reference to bank EJB
    	InitialContext ctx = new InitialContext();
		catalog = (Catalog) ctx.lookup("java:global/SeriesProject-0.0.1-SNAPSHOT/CatalogBean!ch.hevs.bankservice.Catalog");
		adminCatalog = (AdminCatalog) ctx.lookup("java:global/SeriesProject-0.0.1-SNAPSHOT/AdminCatalogBean!ch.hevs.bankservice.AdminCatalog");
			
    	// get categories
		List<Category> categoryList = catalog.getCategories();
		this.categoryNames = new ArrayList<String>();
		for (Category category : categoryList) {
			this.categoryNames.add(category.getName());
		}
		
		this.shows = new ArrayList<Show>();
		
		this.showNames = new ArrayList<String>();
		
		List<Show> showList = catalog.getShows();
		for (Show show : showList) {
			this.shows.add(show);
		}
		
		this.showImageLinks = new ArrayList<String>();
		
    }
 
	public void filterShows() {
	    List<Show> filtered = new ArrayList<>();
	    for (Show show : catalog.getShows()) {
	        boolean matchText = (searchText == null || searchText.isEmpty() ||
	            show.getName().toLowerCase().contains(searchText.toLowerCase()));
	
	        boolean matchCategory = selectedCategory == null || selectedCategory.isEmpty();
	
	        if (!matchCategory) {
	            if (show.getCategories() != null) {
	                matchCategory = show.getCategories().stream()
	                    .anyMatch(c -> c.getName().equalsIgnoreCase(selectedCategory));
	            } else {
	                matchCategory = false;
	            }
	        }
	
	        if (matchText && matchCategory) {
	            filtered.add(show);
	        }
	    }
	    this.shows = filtered;
	}
	
	public String seasonEpisodeSummary(Show show) {
	    StringBuilder sb = new StringBuilder();
	    List<Season> seasons = catalog.getSeasons(show.getId());
	    for (Season season : seasons) {
	        sb.append("Saison ").append(season.getNbSeason())
	        					.append(" (" + season.getPublicationYear() + ")")
	        					.append(" :\n")
	        					.append(" \n");
	        List<Episode> episodes = catalog.getEpisodes(season.getId());
	        for (Episode ep : episodes) {
	            sb.append("  - Episode ").append(" : ")
	            .append(ep.getName())
	            .append(" (" + ep.getDuration() + " minutes)")
	            .append("\n")
	            .append("Description : " + ep.getDescription())
	            .append("\n")
	            .append("Publication year : " + ep.getPublicationYear())
	            .append("\n")
	            .append("\n");
	        }
	        sb.append("\n");
	    }
	    return sb.toString();
	}

	public String deleteSelectedShow() {
	    adminCatalog.deleteShow(selectedShow.getId());
	    this.shows = catalog.getShows();
	    return "welcome.xhtml?faces-redirect=true";
	}
	
	public List<SelectItem> getCategorySelectItems() {
	    List<SelectItem> items = new ArrayList<>();
	    for (Category c : catalog.getCategories()) {
	        items.add(new SelectItem(c.getId(), c.getName()));
	    }
	    return items;
	}
	
	public String saveShow() {
	    List<Category> selectedCategories = new ArrayList<>();
	    for (Long catId : selectedCategoryIds) {
	        Category c = catalog.getCategory(catId);
	        if (c != null) selectedCategories.add(c);
	    }
	    newShow.setCategories(selectedCategories);
	    newShow.setImageLink("/resources/images/defaultShowImage.png");
	    adminCatalog.addShow(newShow);
	    shows = catalog.getShows();
	    newShow = new Show();
	    selectedCategoryIds = new ArrayList<>();
	    return "welcome.xhtml?faces-redirect=true";
	}
	
	public List<String> getHistory() {
		this.history = adminCatalog.getHistory();
    	return history;
    }
	
}