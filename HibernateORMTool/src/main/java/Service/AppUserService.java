package Service;

import Entity.AppUser;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.sql.SQLException;

public class AppUserService{

    public void AddUser(AppUser appUser) throws SQLException {
        Session session = null;
        Transaction transaction = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();

            session.persist(appUser);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();

            }
            throw new SQLException("transaction failed");


        } finally {

            if (session != null) {
                session.close();
            }
        }
    }
    public AppUser findUser(int id) throws SQLException {
        Session session = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();

            return session.get(AppUser.class, id);

        } catch (Exception e) {
            throw new SQLException("Failed to find user", e);

        } finally {
            if (session != null) {
                session.close();
            }
        }
    }

    public void updateUser(AppUser appUser) throws SQLException {
        Session session = null;
        Transaction transaction = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();

            session.merge(appUser);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            throw new SQLException("Failed to update user", e);

        } finally {

            if (session != null) {
                session.close();
            }
        }
    }

    public void deleteUser(int id) throws SQLException {
        Session session = null;
        Transaction transaction = null;

        try {
            session = HibernateUtil.getSessionFactory().openSession();
            transaction = session.beginTransaction();

            AppUser user = session.get(AppUser.class, id);

            if (user != null) {
                session.remove(user);
            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            throw new SQLException("Failed to delete user", e);

        } finally {

            if (session != null) {
                session.close();
            }
        }
    }
}
