package com.hibernate.demo;

public class Demoo {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.CreateEntityManagerFactory();
		System.out.println(emf);
		EntityManager em = emf.CreateEntityManager();
		System.out.println(em);
		EntityTransaction et = em.getTransaction();
		System.out.println(et);
		
		Student st1 = new Student();
		st1.setId(101);
		st1.setName("sravanthi");
		st1.setAge(21);
	et.begin();
	em.persist(st1);
	System.out.println("data saved!!!");
	et.commit();
		
	}

}
