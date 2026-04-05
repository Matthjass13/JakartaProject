package ch.hevs.test;

import java.sql.SQLException;

import org.junit.Test;

import ch.hevs.businessobject.Category;
import ch.hevs.businessobject.Episode;
import ch.hevs.businessobject.Season;
import ch.hevs.businessobject.Show;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import junit.framework.TestCase;

public class PopulateDB extends TestCase {

	@Test
	public void test() throws SQLException, ClassNotFoundException {
		
		EntityTransaction tx = null;
		try {
			
			EntityManagerFactory emf = Persistence.createEntityManagerFactory("bankPU_unitTest");
			EntityManager em = emf.createEntityManager();
			tx = em.getTransaction();
			tx.begin();
			
			Category action = new Category("Action");
			Category horror = new Category("Horror");
			Category fantasy = new Category("Fantasy");
			Category romance = new Category("Romance");
			Category sport = new Category("Sport");
			Category comedy = new Category("Comedy");
			Category drama = new Category("Drama");
			Category scifi = new Category("Scifi");
			
			// PRISON BREAK
			Show prisonBreak = new Show("Prison Break", "/resources/images/prisonBreak.png", 2017, 16);
			prisonBreak.addCategory(action);
			Season prisonBreakS1 = new Season(1, 2017);
			prisonBreakS1.setShow(prisonBreak);
			prisonBreak.addSeason(prisonBreakS1);
			Episode prisonBreakS1E1 = new Episode("Pilot", 44, 2017, "Michael Scofield plans an elaborate scheme to break his brother out of prison.");
			prisonBreakS1E1.setSeason(prisonBreakS1);
			prisonBreakS1.addEpisode(prisonBreakS1E1);
			Episode prisonBreakS1E2 = new Episode("The Old Head", 42, 2017, "Michael faces the first obstacles in his mission to free his brother, Lincoln.");
			prisonBreakS1E2.setSeason(prisonBreakS1);
			prisonBreakS1.addEpisode(prisonBreakS1E2);
			Episode prisonBreakS1E3 = new Episode("Cell Test", 45, 2017, "Michael undergoes a dangerous test to prove his commitment to the escape plan.");
			prisonBreakS1E3.setSeason(prisonBreakS1);
			prisonBreakS1.addEpisode(prisonBreakS1E3);
			
			// THE OFFICE
			Show theOffice = new Show("The Office", "/resources/images/theOffice.png", 2012, 13);
			theOffice.addCategory(romance);
			theOffice.addCategory(comedy);
			Season theOfficeS1 = new Season(1, 2012);
			theOfficeS1.setShow(theOffice);
			theOffice.addSeason(theOfficeS1);
			Season theOfficeS2 = new Season(2, 2013);
			theOfficeS2.setShow(theOffice);
			theOffice.addSeason(theOfficeS2);
			Episode theOfficeS1E1 = new Episode("Pilot", 23, 2012, "Michael Scott, a feckless Dunder Mifflin manager, welcomes a film crew to prepare a documentary and learns that his subsidiary is facing redundancies.");
			theOfficeS1E1.setSeason(theOfficeS1);
			theOfficeS1.addEpisode(theOfficeS1E1);
			Episode theOfficeS1E2 = new Episode("Diversity Day", 23, 2012, "Michael Scott tries to teach the office about diversity.");
			theOfficeS1E2.setSeason(theOfficeS1);
			theOfficeS1.addEpisode(theOfficeS1E2);
			Episode theOfficeS2E3 = new Episode("The Dundies", 23, 2012, "The annual Dundie Awards ceremony takes place.");
			theOfficeS2E3.setSeason(theOfficeS2);
			theOfficeS2.addEpisode(theOfficeS2E3);
			
			// STRANGER THINGS
			Show strangerThings = new Show("Stranger Things", "/resources/images/strangerThings.png", 2022, 16);
			strangerThings.addCategory(horror);
			strangerThings.addCategory(fantasy);
			Season strangerThingsS1 = new Season(1, 2022);
			strangerThingsS1.setShow(strangerThings);
			strangerThings.addSeason(strangerThingsS1);
			Episode strangerThingsS1E1 = new Episode("Chapter One: The Vanishing of Will Byers", 50, 2022, "A young boy goes missing in Hawkins, Indiana.");
			strangerThingsS1E1.setSeason(strangerThingsS1);
			strangerThingsS1.addEpisode(strangerThingsS1E1);
			Episode strangerThingsS1E2 = new Episode("Chapter Two: The Weirdo on Maple Street", 51, 2022, "The kids discover a girl with strange powers.");
			strangerThingsS1E2.setSeason(strangerThingsS1);
			strangerThingsS1.addEpisode(strangerThingsS1E2);
			Episode strangerThingsS1E3 = new Episode("Chapter Three: Holly, Jolly", 51, 2022, "The investigation into Will's disappearance deepens.");
			strangerThingsS1E3.setSeason(strangerThingsS1);
			strangerThingsS1.addEpisode(strangerThingsS1E3);
			
			// ONE PIECE
			Show onePiece = new Show("One Piece", "/resources/images/onePiece.png", 2023, 13);
			onePiece.addCategory(action);
			onePiece.addCategory(fantasy);
			Season onePieceS1 = new Season(1, 2023);
			onePieceS1.setShow(onePiece);
			onePiece.addSeason(onePieceS1);
			Episode onePieceS1E1 = new Episode("Romance Dawn", 65, 2023, "Stranded on a sinking boat, carefree Luffy begins his journey in search of a pirate king's lost treasure.");
			onePieceS1E1.setSeason(onePieceS1);
			onePieceS1.addEpisode(onePieceS1E1);
			Episode onePieceS1E2 = new Episode("The Man in the straw hat", 56, 2023, "After securing a map to the Grand Line, Luffy, Nami and Zoro are taken hostage by a no-nonsense clown.");
			onePieceS1E2.setSeason(onePieceS1);
			onePieceS1.addEpisode(onePieceS1E2);
			Episode onePieceS1E3 = new Episode("Tell no tales", 58, 2023, "In need of a proper ship, the gang reaches Syrup Village and meets the cheerful Usopp and his best friend Kaya.");
			onePieceS1E3.setSeason(onePieceS1);
			onePieceS1.addEpisode(onePieceS1E3);
			
			// THE GOOD DOCTOR
			Show theGoodDoctor = new Show("The Good Doctor", "/resources/images/theGoodDoctor.png", 2022, 16);
			theGoodDoctor.addCategory(drama);
			Season theGoodDoctorS1 = new Season(1, 2022);
			theGoodDoctorS1.setShow(theGoodDoctor);
			theGoodDoctor.addSeason(theGoodDoctorS1);
			Season theGoodDoctorS2 = new Season(2, 2022);
			theGoodDoctorS2.setShow(theGoodDoctor);
			theGoodDoctor.addSeason(theGoodDoctorS2);
			Episode theGoodDoctorS1E1 = new Episode("Burnt Food", 43, 2022, "A young surgeon with autism relocates to California to complete his training and relies on his top-notch skills to disprove his colleagues' skepticism.");
			theGoodDoctorS1E1.setSeason(theGoodDoctorS1);
			theGoodDoctorS1.addEpisode(theGoodDoctorS1E1);
			Episode theGoodDoctorS1E2 = new Episode("Mount Rushmore", 43, 2022, "When prejudices about his autism force Shaun to sit on the sidelines at St.Bonaventure, his colleagues don't hesitate to claim credit for his ideas.");
			theGoodDoctorS1E2.setSeason(theGoodDoctorS1);
			theGoodDoctorS1.addEpisode(theGoodDoctorS1E2);
	
			// SQUID GAME
			Show squidGame = new Show("Squid Game", "/resources/images/squidGame.png", 2021, 18);
			squidGame.addCategory(drama);
			squidGame.addCategory(horror);
			squidGame.addCategory(action);
			Season squidGameS1 = new Season(1, 2021);
			squidGameS1.setShow(squidGame);
			squidGame.addSeason(squidGameS1);
			Episode squidGameS1E1 = new Episode("Red Light, Green Light", 55, 2021, "Hundreds of cash-strapped players accept a strange invitation to compete in children's games.");
			squidGameS1E1.setSeason(squidGameS1);
			squidGameS1.addEpisode(squidGameS1E1);
			Episode squidGameS1E2 = new Episode("Hell", 62, 2021, "The players reconsider returning to the deadly game as their real-world problems catch up to them.");
			squidGameS1E2.setSeason(squidGameS1);
			squidGameS1.addEpisode(squidGameS1E2);
			Episode squidGameS1E3 = new Episode("The Man with the Umbrella", 55, 2021, "As alliances form among the players, the next game tests their precision and nerves.");
			squidGameS1E3.setSeason(squidGameS1);
			squidGameS1.addEpisode(squidGameS1E3);

			// THE QUEEN'S GAMBIT
			Show queensGambit = new Show("The Queen's Gambit", "/resources/images/queensGambit.png", 2020, 13);
			queensGambit.addCategory(drama);
			queensGambit.addCategory(sport);
			Season queensGambitS1 = new Season(1, 2020);
			queensGambitS1.setShow(queensGambit);
			queensGambit.addSeason(queensGambitS1);
			Episode queensGambitS1E1 = new Episode("Openings", 59, 2020, "Orphaned at nine, prodigious introvert Beth Harmon discovers her passion for chess.");
			queensGambitS1E1.setSeason(queensGambitS1);
			queensGambitS1.addEpisode(queensGambitS1E1);
			Episode queensGambitS1E2 = new Episode("Exchanges", 64, 2020, "Beth competes in her first tournament and begins making a name for herself.");
			queensGambitS1E2.setSeason(queensGambitS1);
			queensGambitS1.addEpisode(queensGambitS1E2);
			Episode queensGambitS1E3 = new Episode("Doubled Pawns", 46, 2020, "As her star rises, Beth’s demons also begin to show.");
			queensGambitS1E3.setSeason(queensGambitS1);
			queensGambitS1.addEpisode(queensGambitS1E3);

			// BLACK MIRROR
			Show blackMirror = new Show("Black Mirror", "/resources/images/blackMirror.png", 2011, 16);
			blackMirror.addCategory(scifi);
			Season blackMirrorS1 = new Season(1, 2011);
			blackMirrorS1.setShow(blackMirror);
			blackMirror.addSeason(blackMirrorS1);
			Episode blackMirrorS1E1 = new Episode("The National Anthem", 44, 2011, "A twisted political satire where the UK Prime Minister faces a shocking dilemma.");
			blackMirrorS1E1.setSeason(blackMirrorS1);
			blackMirrorS1.addEpisode(blackMirrorS1E1);
			Episode blackMirrorS1E2 = new Episode("Fifteen Million Merits", 62, 2011, "In a dystopian world, people earn merits by cycling, and dream of a better life.");
			blackMirrorS1E2.setSeason(blackMirrorS1);
			blackMirrorS1.addEpisode(blackMirrorS1E2);
			Episode blackMirrorS1E3 = new Episode("The Entire History of You", 49, 2011, "A future where people can replay memories leads to obsession and paranoia.");
			blackMirrorS1E3.setSeason(blackMirrorS1);
			blackMirrorS1.addEpisode(blackMirrorS1E3);
			
			// GAME OF THRONES
			Show gameOfThrones = new Show("Game of Thrones", "/resources/images/gameOfThrones.png", 2011, 18);
			gameOfThrones.addCategory(fantasy);
			gameOfThrones.addCategory(drama);
			Season gotS1 = new Season(1, 2011);
			gotS1.setShow(gameOfThrones);
			gameOfThrones.addSeason(gotS1);
			Episode gotS1E1 = new Episode("Winter Is Coming", 62, 2011, "Ned Stark learns of troubling events in the realm as King Robert arrives in Winterfell.");
			gotS1E1.setSeason(gotS1);
			gotS1.addEpisode(gotS1E1);
			Episode gotS1E2 = new Episode("The Kingsroad", 56, 2011, "The Stark family splits up as Jon Snow heads to the Wall and Ned rides south.");
			gotS1E2.setSeason(gotS1);
			gotS1.addEpisode(gotS1E2);
			Episode gotS1E3 = new Episode("Lord Snow", 58, 2011, "Ned joins the King's Council in King's Landing while Jon trains with the Night's Watch.");
			gotS1E3.setSeason(gotS1);
			gotS1.addEpisode(gotS1E3);

			// THE WALKING DEAD
			Show walkingDead = new Show("The Walking Dead", "/resources/images/walkingDead.png", 2010, 18);
			walkingDead.addCategory(horror);
			walkingDead.addCategory(drama);
			Season twdS1 = new Season(1, 2010);
			twdS1.setShow(walkingDead);
			walkingDead.addSeason(twdS1);
			Episode twdS1E1 = new Episode("Days Gone Bye", 67, 2010, "Rick Grimes wakes up from a coma to find the world overrun by zombies.");
			twdS1E1.setSeason(twdS1);
			twdS1.addEpisode(twdS1E1);
			Episode twdS1E2 = new Episode("Guts", 45, 2010, "Rick joins a group of survivors and faces danger in zombie-infested Atlanta.");
			twdS1E2.setSeason(twdS1);
			twdS1.addEpisode(twdS1E2);
			Episode twdS1E3 = new Episode("Tell It to the Frogs", 44, 2010, "Rick reunites with his family, while tensions rise in the survivor camp.");
			twdS1E3.setSeason(twdS1);
			twdS1.addEpisode(twdS1E3);

			
			em.persist(action);
			em.persist(comedy);
			em.persist(fantasy);
			em.persist(horror);
			em.persist(romance);
			em.persist(sport);
			
			em.persist(prisonBreak);
			em.persist(theOffice);
			em.persist(strangerThings);
			em.persist(onePiece);
			em.persist(theGoodDoctor);
			em.persist(squidGame);
			em.persist(queensGambit);
			em.persist(blackMirror);
			em.persist(gameOfThrones);
			em.persist(walkingDead);
		
			tx.commit();
		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}