package festival.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;


public class HibernateUtils {
    private static final Logger logger = LogManager.getLogger(HibernateUtils.class);
    private static final SessionFactory factory = buildSessionFactory();

    private static SessionFactory buildSessionFactory(){
        logger.info("Function buildSessionFactory started.");
        return new Configuration().configure().buildSessionFactory();
    }

    public static Session getSession(){
        logger.info("Creates a session using getSession.");
        return factory.openSession();
    }

    public static void closeSession(){
        logger.info("SessionFactory closed.");
        factory.close();
    }
}
