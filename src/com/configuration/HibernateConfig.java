package com.configuration;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.entity.UserRegistration;

public class HibernateConfig {
	 public static final SessionFactory getSessionFactory() {
	    	Configuration cfg = new Configuration();
	    	cfg.configure("hibernate.xml");
	    	cfg.addAnnotatedClass(UserRegistration.class);
	    	SessionFactory factory = cfg.buildSessionFactory();
	    	return factory;
	    	
}

}