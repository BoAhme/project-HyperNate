package Dao;

import Models.Actor;
import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.List;

public class DBActor {

    // ✅ GET ALL
    public List<Actor> getAll() {
        try (Session session = DBConfig.SESSION_FACTORY.openSession()) {
            return session.createQuery("FROM Actor", Actor.class).list();
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        }
        return null;
    }

    // ✅ GET BY ID
    public Actor getById(Integer actor_Id) {
        try (Session session = DBConfig.SESSION_FACTORY.openSession()) {
            return session.get(Actor.class, actor_Id);
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        }
        return null;
    }

    // ✅ INSERT
    public Integer insert(Actor actor) {
        Transaction transaction = null;
        int actor_id = 0;
        try (Session session = DBConfig.SESSION_FACTORY.openSession()) {
            transaction = session.beginTransaction();
            actor_id = (Integer) session.save(actor);
            transaction.commit();
        } catch (Exception ex) {
            if (transaction != null) transaction.rollback();
            System.err.println(ex.getMessage());
        }
        return actor_id;
    }

    // ✅ UPDATE
    public void update(Actor actor) {
        Transaction transaction = null;
        try (Session session = DBConfig.SESSION_FACTORY.openSession()) {
            transaction = session.beginTransaction();
            session.update(actor);
            transaction.commit();
        } catch (Exception ex) {
            if (transaction != null) transaction.rollback();
            System.err.println(ex.getMessage());
        }
    }

    // ✅ DELETE
    public void delete(Integer actor_Id) {
        Transaction transaction = null;
        try (Session session = DBConfig.SESSION_FACTORY.openSession()) {
            transaction = session.beginTransaction();
            Actor actor = session.get(Actor.class, actor_Id);
            if (actor != null) {
                session.delete(actor);
            }
            transaction.commit();
        } catch (Exception ex) {
            if (transaction != null) transaction.rollback();
            System.err.println(ex.getMessage());
        }
    }
}