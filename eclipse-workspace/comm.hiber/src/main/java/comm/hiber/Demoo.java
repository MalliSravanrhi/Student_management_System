package comm.hiber;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class Demoo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub


         EntityManagerFactory emf = Persistence.createEntityManagerFactory("girish");
        		 System.out.println(emf);
          EntityManager em = emf.createEntityManager();
          System.out.println(em);
         EntityTransaction et = em.getTransaction();
           System.out.println(et);
//         Sstudent st1=new Sstudent();
//       st1.setId(101);
//     st1.setName("Deepu");
//          st1.setAge (22);
//            et.begin();
//      em.persist (st1); 
//          System.out.println("data saved!!!");
//          et.commit();
           String hql = "from student where age=?1 and name=?2";
           Query query=em.createQuery(hql);
           query.setParameter(1, 22);
           query.setParameter(2, "Deepu");
           List<Sstudent> list=query.getResultList();
           for(Sstudent student:list) {
        	   System.out.println(student.getId()+" "+student.getName()+" "+student.getAge());
           }

	}

}
