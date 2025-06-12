import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Configuration;
import org.hibernate.service.ServiceRegistry;

public class AppGetInfo {
    public static void main(String[] args) {
        Alien obj = new Alien();

        Configuration config = new Configuration().configure().addAnnotatedClass(Alien.class);
        ServiceRegistry serviceRegistry = new StandardServiceRegistryBuilder().applySettings(config.getProperties()).build();
        SessionFactory sf = config.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();
//        for(int i = 100; i <= 106; i++) {
//            obj = (Alien) session.get(Alien.class, i);
//            //tx.commit();
//            System.out.println(obj);
//        }
        obj = (Alien) session.get(Alien.class, 100);
        System.out.println(obj);
        obj = (Alien) session.get(Alien.class, 100);
        System.out.println(obj);
        tx.commit();
    }
}
