package Dao;

import Models.Actor;
import Models.Director;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class DBDirector {
    public List get(Integer director_id) {

        try (Session session = DBConfig.SESSION_FACTORY.openSession()) {

            return session.createQuery("FROM Director ").list();

            //  return session.createSQLQuery("select * from Actor").addEntity(Actor.class).list();

        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        }

        return null;
    }
    public Integer insert(Director director) {

        Transaction transaction = null;
        int director_id = 0;

        try (Session session = DBConfig.SESSION_FACTORY.openSession()) {

            transaction = session.beginTransaction();

            director_id = (Integer) session.save(director);

            transaction.commit();

        } catch (Exception ex) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println(ex.getMessage());
        }

        return director_id;
    }
    public void update(Director director) {

        Transaction transaction = null;

        try (Session session = DBConfig.SESSION_FACTORY.openSession()) {

            transaction = session.beginTransaction();

            session.update(director);

            transaction.commit();

        } catch (Exception ex) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println(ex.getMessage());
        }
    }
    public void delete(Director director) {

        Transaction transaction = null;

        try (Session session = DBConfig.SESSION_FACTORY.openSession()) {

            transaction = session.beginTransaction();

            session.delete(director); // ✅ امسح الـ director اللي اتبعتلك

            transaction.commit();

        } catch (Exception ex) {
            if (transaction != null) {
                transaction.rollback();
            }
            System.err.println(ex.getMessage());
        }
    }
    public Director getById(Integer director_id) {
        try (Session session = DBConfig.SESSION_FACTORY.openSession()) {
            return session.get(Director.class, director_id);
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        }
        return null;
    }
}
