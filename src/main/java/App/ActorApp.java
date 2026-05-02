package App;

import Dao.DBConfig;
import Models.Actor;
import Models.Director;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.ArrayList;
import java.util.List;
import criteria.GenericDao;
import criteria.FilterQuery;
import criteria.Operator;

public class ActorApp {

    public static void main(String[] args) {
        try (Session session = DBConfig.SESSION_FACTORY.openSession()) {
            Transaction tx = session.beginTransaction();

            // ===== INSERT DATA =====
            Actor a1 = new Actor(); a1.setName("Leonardo DiCaprio"); session.save(a1);
            Actor a2 = new Actor(); a2.setName("Tom Hardy"); session.save(a2);
            Actor a3 = new Actor(); a3.setName("Sam Neill"); session.save(a3);

            Director d1 = new Director(); d1.setName("Christopher Nolan"); session.save(d1);
            Director d2 = new Director(); d2.setName("Steven Spielberg"); session.save(d2);

            tx.commit();
            System.out.println("--- Data inserted ---\n");

            // ===== DEFINE DAOs =====
            GenericDao<Actor> actorDao = new GenericDao<>(Actor.class);
            GenericDao<Director> dirDao = new GenericDao<>(Director.class);

            // ===== TEST 1: LIKE 'Leo' =====
            System.out.println("Actors with 'Leo' in name:");
            List<FilterQuery> actorFilters1 = new ArrayList<>();
            actorFilters1.add(new FilterQuery("name", "Leo", Operator.LIKE));
            List<Actor> actors1 = actorDao.findWithDynamicFilter(actorFilters1, 1, 10);
            System.out.println("Found: " + actors1.size());
            for (Actor a : actors1) {
                System.out.println(" - " + a.getName());
            }

            // ===== TEST 2: LIKE 'Tom' =====
            System.out.println("\nActors with 'Tom' in name:");
            List<FilterQuery> actorFilters2 = new ArrayList<>();
            actorFilters2.add(new FilterQuery("name", "Tom", Operator.LIKE));
            List<Actor> actors2 = actorDao.findWithDynamicFilter(actorFilters2, 1, 10);
            System.out.println("Found: " + actors2.size());
            for (Actor a : actors2) {
                System.out.println(" - " + a.getName());
            }

            // ===== TEST 3: EQ (exact match) =====
            System.out.println("\nActors with exact name 'Sam Neill':");
            List<FilterQuery> actorFilters3 = new ArrayList<>();
            actorFilters3.add(new FilterQuery("name", "Sam Neill", Operator.EQ));
            List<Actor> actors3 = actorDao.findWithDynamicFilter(actorFilters3, 1, 10);
            System.out.println("Found: " + actors3.size());
            for (Actor a : actors3) {
                System.out.println(" - " + a.getName());
            }

            // ===== TEST 4: ID >= 1 (Directors) =====
            System.out.println("\nDirectors with ID >= 1:");
            List<FilterQuery> dirFilters = new ArrayList<>();
            dirFilters.add(new FilterQuery("id", 1, Operator.GE, "number"));
            List<Director> dirs = dirDao.findWithDynamicFilter(dirFilters, 1, 10);
            System.out.println("Found: " + dirs.size());
            for (Director d : dirs) {
                System.out.println(" - " + d.getName() + " (ID: " + d.getId() + ")");
            }

            // ===== TEST 5: Pagination =====
            System.out.println("\nDirectors Page 1 (size 1):");
            List<Director> page1 = dirDao.findWithDynamicFilter(
                    new ArrayList<FilterQuery>(), 1, 1
            );
            for (Director d : page1) {
                System.out.println(" - " + d.getName());
            }

            System.out.println("\nDirectors Page 2 (size 1):");
            List<Director> page2 = dirDao.findWithDynamicFilter(
                    new ArrayList<FilterQuery>(), 2, 1
            );
            for (Director d : page2) {
                System.out.println(" - " + d.getName());
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        } finally {
            DBConfig.shutdown();
        }
    }
}