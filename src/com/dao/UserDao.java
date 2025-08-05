package com.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.configuration.HibernateConfig;
import com.entity.UserRegistration;

public class UserDao {

    public boolean register(UserRegistration user) {
        SessionFactory factory = HibernateConfig.getSessionFactory();
        Session session = factory.openSession();

        Query<UserRegistration> query = session.createQuery("from UserRegistration where email = :email");
        query.setParameter("email", user.getEmail());

        if (!query.list().isEmpty()) {
            session.close();
            return false; // Email already exists
        }

        Transaction tx = session.beginTransaction();
        session.save(user);
        tx.commit();
        session.close();

        return true;
    }
    public boolean checkLogin(String email, String password) {
        SessionFactory factory = HibernateConfig.getSessionFactory();
        Session session = factory.openSession();

        Query<UserRegistration> query = session.createQuery(
            "from UserRegistration where email = :email and password = :password", UserRegistration.class);
        query.setParameter("email", email);
        query.setParameter("password", password);

        UserRegistration user = query.uniqueResult();
        session.close();

        return user != null;
    }
    public boolean updatePassword(String email, String newPassword) {
        SessionFactory factory = HibernateConfig.getSessionFactory();
        Session session = factory.openSession();

        Query<UserRegistration> query = session.createQuery(
            "from UserRegistration where email = :email", UserRegistration.class);
        query.setParameter("email", email);
        UserRegistration user = query.uniqueResult();

        if (user == null) {
            session.close();
            return false;
        }

        Transaction tx = session.beginTransaction();
        user.setPassword(newPassword);
        session.update(user);
        tx.commit();
        session.close();

        return true;
    }

}
