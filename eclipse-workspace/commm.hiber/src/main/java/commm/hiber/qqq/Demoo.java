package commm.hiber.qqq;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Demoo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("girish");
		System.out.println(emf);
        EntityManager em = emf.createEntityManager();
        System.out.println(em);
        EntityTransaction et = em.getTransaction();
        System.out.println(et);
        Car c1 = new Car();
        c1.setId(101);
        c1.setModel("BMW");
        c1.setPrice(7500000);
        Engine e1= new Engine();
//        e1.setId(1);
//        e1.setType("petrol");
//        e1.setCc(2021);
        c1.setEngine(e1);
        
        et.begin();
        em.persist(e1);
        et.commit();

	}

}
