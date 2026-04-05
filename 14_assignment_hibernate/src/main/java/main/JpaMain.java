package main;

import java.util.List;
import java.util.Scanner; 

import entity.StudentCourse;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

public class JpaMain{
	private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("mypunit");
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		int choice;

		do {
			System.out.println("\n--- Academics Management System ---");
			System.out.println("\n1. Insert learner data");
			System.out.println("2. Fetch all learner details");
			System.out.println("3. Fetch learners enrolled in course");
			System.out.println("4. Fetch learners whose fees paid > 10000");
			System.out.println("5. Update course by email");
			System.out.println("6. Sort learners by fees paid (descending)");
			System.out.println("7. Count total learners");
			System.out.println("8. Delete learner by email");
			System.out.println("9. Delete learners with status ('Dropped')");
			System.out.println("10. Fetch learners whose name starts with A");
			System.out.println("11. Fetch learners whose age is between 20 and 50");
			System.out.println("12. Find learner with highest fees paid");
			System.out.println("13. Calculate average fees paid per course");
			System.out.println("14. Exit");


			System.out.println("Enter your choice: ");
			choice = sc.nextInt();
			sc.nextLine();

			switch (choice) {
			case 1:
				insertStudent(sc);
				break;
			case 2:
				fetchAllStudent(sc);
				break;
			case 3:
				fetchStudentsByCourse(sc);
				break;
			case 4:
				fetchHighPayingStudents(sc);
				break;
			case 5:
				updateCourseByEmail(sc);
				break;
			case 6:
				sortByFeesDesc(sc);
				break;
			case 7:
				countTotalStudents(sc);
				break;
			case 8:
				deleteStudentByEmail(sc);
				break;
			case 9:
				bulkDeleteDropped(sc);
				break;
			case 10:
				nameStartsWithA(sc);
				break;
			case 11:
				ageBetween20And30(sc);
				break;
			case 12:
				findMaxFeeStudent(sc);
				break;
			case 13:
				averageFeePerCourse(sc);
				break;
			case 14:
				System.out.println("Exiting...");
				break;
			default:
				System.out.println("Invalid choice.");

			}
		} while (choice != 14);
	}
	
	public static void insertStudent(Scanner sc) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            StudentCourse stud = new StudentCourse();

            System.out.println("Enter Name ");
            String name = sc.nextLine();
            while(!ValidationUtil.isValidName(name)) {
                System.out.println("Invalid name");
                name = sc.nextLine();
            }
            stud.setName(name);

            System.out.println("Enter Email ");
            String email = sc.nextLine();
            while(!ValidationUtil.isValidEmail(email)) {
                System.out.println("Invalid email");
                email = sc.nextLine();
            }
            stud.setEmail(email);

            System.out.println("Enter Age ");
            int age = sc.nextInt();
            sc.nextLine();
            while(!ValidationUtil.isValidAge(age)) {
                System.out.println("Invalid age");
                age = sc.nextInt();
            }
            stud.setAge(age);

            System.out.println("Enter Course ");
            String course = sc.nextLine();
            while(!ValidationUtil.isNotEmpty(course)) {
                System.out.println("Course cannot be empty");
                course = sc.nextLine();
            }
            stud.setCourse(course);

            System.out.println("Enter Status (DROPPED OR ACTIVE) ");
            String status = sc.nextLine();
            while(!ValidationUtil.isValidStatus(status)) {
                System.out.println("Invalid status");
                status = sc.nextLine();
            }
            stud.setStatus(status);

            System.out.println("Enter feespaid ");
            int fees = sc.nextInt();
            sc.nextLine();
            while(!ValidationUtil.isValidFees(fees)) {
                System.out.println("Invalid fees");
                fees = sc.nextInt();
            }
            stud.setFeespaid(fees);

            em.persist(stud);
            tx.commit();
            System.out.println("Learner Details added Successfully");

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            System.out.println("Transaction roll back takes place");
        }
        em.close();
    }
	
	public static void fetchAllStudent(Scanner sc) {
		EntityManager em = emf.createEntityManager();

		try {
			System.out.println("------- ALL LEARNER DETAILS ---------");
			String query = "Select u from StudentCourse u";
			TypedQuery<StudentCourse> q = em.createQuery(query,StudentCourse.class);
			List<StudentCourse>list = q.getResultList();
			
			for(StudentCourse s : list) {
				System.out.println(s);
			}
		}catch(Exception e) {
			System.out.println(e);
		}
		em.close();
	}
	
	public static void fetchStudentsByCourse(Scanner sc) {
	    EntityManager em = emf.createEntityManager();

	    try {
	        System.out.println("Enter course name:");
	        String course = sc.nextLine();  
	        System.out.println("------- " + course.toUpperCase() + " COURSE LEARNER DETAILS ---------");
	        String jpql = "SELECT u FROM StudentCourse u WHERE u.course = :course";
	        TypedQuery<StudentCourse> query = em.createQuery(jpql, StudentCourse.class);
	        query.setParameter("course", course);
	        List<StudentCourse> list = query.getResultList();
	        if (list.isEmpty()) {
	            System.out.println("No learners found for this course.");
	        } else {
	            for (StudentCourse s : list) {
	                System.out.println(s);
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    } finally {
	        em.close();
	    }
	}

	
	public static void fetchHighPayingStudents(Scanner sc) { 
		EntityManager em = emf.createEntityManager();

		try {
			System.out.println("------- LEARNERS WITH FEES PAID MORE THAN 10K ---------");
			String query = "Select u.name,u.email from StudentCourse u Where u.feespaid > 10000";
			TypedQuery<Object[]> q = em.createQuery(query,Object[].class);
			List<Object[]>list = q.getResultList();
			
			for(Object[] o : list) {
				System.out.println("Name : "+o[0]+"\t Email : "+o[1]);
			}
		}catch(Exception e) {
			System.out.println(e);
		}
		em.close();
	}
	
	public static void updateCourseByEmail(Scanner sc) {
    EntityManager em = emf.createEntityManager();
    EntityTransaction tx = em.getTransaction();

    try {
        tx.begin();

        System.out.println("Enter learner email to change the course ");
        String email = sc.nextLine();
        while(!ValidationUtil.isValidEmail(email)) {
            System.out.println("Invalid email");
            email = sc.nextLine();
        }

        System.out.println("Enter new Course name ");
        String nCourse = sc.nextLine();
        while(!ValidationUtil.isNotEmpty(nCourse)) {
            System.out.println("Course cannot be empty");
            nCourse = sc.nextLine();
        }

        String query =
                "UPDATE StudentCourse s SET s.course = :course WHERE s.email = :email";

        Query q = em.createQuery(query);
        q.setParameter("course", nCourse);
        q.setParameter("email", email);

        int affectedRow = q.executeUpdate();

        if (affectedRow > 0)
            System.out.println("Learner course updated successfully");
        else
            System.out.println("No Learner present with this email");

        tx.commit();

    } catch (Exception e) {
        if (tx != null) tx.rollback();
    } finally {
        em.close();
    }
}

	
	public static void sortByFeesDesc(Scanner sc) {   
		 EntityManager em = emf.createEntityManager();
		 
		 try {
			String query = "SELECT u from StudentCourse u ORDER BY feespaid Desc"; 
			TypedQuery<StudentCourse>q = em.createQuery(query,StudentCourse.class);
			List<StudentCourse>list = q.getResultList();
			
			System.out.println("Learner With FeesPaid from highest to lowest");
			for(StudentCourse s : list) {
				System.out.println(s);
			}
		 }catch(Exception e){
			 
			 System.out.println(e);
		 }finally {
			 em.close();
		 }
	}
	
	public static void countTotalStudents(Scanner sc) { 
		 EntityManager em = emf.createEntityManager();
		 try {
			String query = "SELECT COUNT(s) from StudentCourse s"; 
			TypedQuery<Long>q = em.createQuery(query,Long.class);
			Long count = q.getSingleResult();
		
			System.out.println("TOTAL LEARNERS : "+count);
			
		 }catch(Exception e){
			 System.out.println(e);
		 }finally {
			 em.close();
		 }
	}
	
	public static void deleteStudentByEmail(Scanner sc) {
    EntityManager em = emf.createEntityManager();
    EntityTransaction tx = em.getTransaction();

    try {
        tx.begin();
        System.out.println("Enter email to delete learner data ");
        String email = sc.nextLine().trim().toLowerCase();

        while(!ValidationUtil.isValidEmail(email)) {
            System.out.println("Invalid email");
            email = sc.nextLine().trim().toLowerCase();
        }

        String query =
                "DELETE FROM StudentCourse s WHERE s.email =:email";

        Query q = em.createQuery(query);
        q.setParameter("email", email);
        int affectedrow = q.executeUpdate();

        if (affectedrow > 0)
            System.out.println("learner data deleted successfully ");
        else
            System.out.println("learner email not found");

        tx.commit();

    } catch (Exception e) {
        if (tx != null) tx.rollback();
        System.out.println("rollback takes place");
    } finally {
        em.close();
    }
}
	
	public static void bulkDeleteDropped(Scanner sc) {
		EntityManager em = emf.createEntityManager();
		 EntityTransaction tx = em.getTransaction();
		 
		 try {
			 tx.begin();
			 System.out.println("DELETING DROPPED LEARNER DATA");
			 
			String query = "DELETE FROM StudentCourse s WHERE s.status =: status"; 
			Query q = em.createQuery(query);
			q.setParameter("status", "dropped");
			int affectedrow = q.executeUpdate();
		
			if(affectedrow > 0) {
				System.out.println("Learner data deleted successfully ");
			}
			else {
				System.out.println("Learner email not found");
			}
			tx.commit();
		 }catch(Exception e){
			 if(tx != null)
				 tx.rollback();
			 System.out.println("rollback takes place");
		 }finally {
			 em.close();
		 }
	}
	
	public static void nameStartsWithA(Scanner sc) {
		EntityManager em = emf.createEntityManager();

		try {
			System.out.println("------- LEARNER NAME START WITH A DETAILS ---------");

			String query = "SELECT u FROM StudentCourse u WHERE LOWER(u.name) LIKE :name";
			TypedQuery<StudentCourse> q = em.createQuery(query, StudentCourse.class);

			q.setParameter("name", "a%");  // starts with A

			List<StudentCourse> list = q.getResultList();

			for (StudentCourse s : list) {
			    System.out.println(s);
			}

		}catch(Exception e) {
			System.out.println(e);
		}
		em.close();
	}
	
	public static void ageBetween20And30(Scanner sc) {
		EntityManager em = emf.createEntityManager();

		try {
			System.out.println("------- LEARNER AGE FROM 20-50 ---------");

			String query = "SELECT u FROM StudentCourse u WHERE u.age BETWEEN 20 AND 50";
			TypedQuery<StudentCourse> q = em.createQuery(query, StudentCourse.class);

			List<StudentCourse> list = q.getResultList();

			for (StudentCourse s : list) {
			    System.out.println(s);
			}

		}catch(Exception e) {
			System.out.println(e);
		}
		em.close();
	}
	
	public static void findMaxFeeStudent(Scanner sc) {
		EntityManager em = emf.createEntityManager();

		try {
			System.out.println("-------MAXIMUM FEES PAID ---------");
			String query = "Select u.name,u.email from StudentCourse u Where u.feespaid = (Select MAX(s.feespaid) from StudentCourse s)";
			TypedQuery<Object[]> q = em.createQuery(query,Object[].class);
			List<Object[]>list = q.getResultList();
			
			for(Object[] o : list) {
				System.out.println("Name : "+o[0]+"\t Email : "+o[1]);
			}
		}catch(Exception e) {
			System.out.println(e);
		}
		em.close();
	}
	
	public static void averageFeePerCourse(Scanner sc) {
		EntityManager em = emf.createEntityManager();

		try {
			System.out.println("-------AVERAGE FEES PAID LEARNER---------");
			String query ="SELECT u.course, AVG(u.feespaid) FROM StudentCourse u GROUP BY u.course";
			TypedQuery<Object[]>q = em.createQuery(query,Object[].class);
			List<Object[]>list = q.getResultList();
			
			for(Object[] avg : list) {
				System.out.println("Course : "+avg[0]+"    Average Fees Paid : "+avg[1]);
			}
		}catch(Exception e) {
			System.out.println(e);
		}
		em.close();
	}
	
}
