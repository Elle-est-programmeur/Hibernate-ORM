import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

import java.util.Scanner;


public class App {
    public static void main(String[] args) {
        Alien alien = new Alien();
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the id of the alien: ");
        int id = scanner.nextInt();
        System.out.println("Enter the name of the alien: ");
        String name = scanner.next();
        System.out.println("Enter the description of the alien: ");
        String color = scanner.next();
        alien.setAid(id);
        alien.setAname(name);
        alien.setColor(color);


//        Configuration config = new Configuration().configure().addAnnotatedClass(Alien.class);
//        ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder().applySettings(config.getProperties()).build();
//        SessionFactory sf = config.buildSessionFactory();
//        Session session = sf.openSession();
        Configuration config = new Configuration().configure().addAnnotatedClass(Alien.class);
        ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder().applySettings(config.getProperties()).build();
        SessionFactory sessionFactory = config.buildSessionFactory(serviceRegistry);
        Session session = sessionFactory.openSession();

        Transaction tx = session.beginTransaction();
        session.persist(alien);

        tx.commit();
    }
}
