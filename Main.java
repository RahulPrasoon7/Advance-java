package com.main;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

import com.entity.Customer;

public class Main {

	public static void main(String[] args) {

		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		cfg.addAnnotatedClass(Customer.class);

		SessionFactory sf = cfg.buildSessionFactory();

		Scanner sc = new Scanner(System.in);

		while (true) {

			System.out.println("\n1. Add");
			System.out.println("2. View");
			System.out.println("3. Update");
			System.out.println("4. Delete");
			System.out.println("5. Exit");

			System.out.print("Enter Choice : ");
			int choice = sc.nextInt();

			switch (choice) {

			case 1:

				Customer c = new Customer();

				System.out.print("Enter Id : ");
				c.setId(sc.nextInt());

				System.out.print("Enter Name : ");
				c.setName(sc.next());

				System.out.print("Enter Email : ");
				c.setEmail(sc.next());

				System.out.print("Enter City : ");
				c.setCity(sc.next());

				System.out.print("Enter Age : ");
				c.setAge(sc.nextInt());

				sc.nextLine();

				System.out.print("Enter Address : ");
				c.setAddress(sc.nextLine());

				Session s1 = sf.openSession();
				Transaction tx1 = s1.beginTransaction();

				String hql = "INSERT INTO customer (id, name, email, city, age, address) "
						+ "VALUES (:id, :name, :email, :city, :age, :address)";

				MutationQuery query = s1.createNativeMutationQuery(hql);

				query.setParameter("id", c.getId());
				query.setParameter("name", c.getName());
				query.setParameter("email", c.getEmail());
				query.setParameter("city", c.getCity());
				query.setParameter("age", c.getAge());
				query.setParameter("address", c.getAddress());

				int result = query.executeUpdate();
				System.out.println("Customer Added");

				tx1.commit();
				s1.close();
				break;
			case 2:

				Session s2 = sf.openSession();

				String hq2 = "SELECT * FROM customer";

				List<Customer> list = s2.createNativeQuery(hq2, Customer.class).getResultList();

				for (Customer cust : list) {
					System.out.println(cust);

				}
				s2.close();
				break;
			case 3:

			    System.out.print("Enter Customer Id to Update : ");
			    int id = sc.nextInt();

			    sc.nextLine(); 

			    System.out.print("Enter New Name : ");
			    String name = sc.nextLine();

			    System.out.print("Enter New Email : ");
			    String email = sc.nextLine();

			    System.out.print("Enter New City : ");
			    String city = sc.nextLine();

			    System.out.print("Enter New Age : ");
			    int age = sc.nextInt();

			    sc.nextLine(); 

			    System.out.print("Enter New Address : ");
			    String address = sc.nextLine();

			    Session s3 = sf.openSession();
			    Transaction tx3 = s3.beginTransaction();

			    String sql = "UPDATE customer SET name=:name, email=:email, city=:city, age=:age, address=:address WHERE id=:id";

			    MutationQuery query1 = s3.createNativeMutationQuery(sql);

			    query1.setParameter("id", id);
			    query1.setParameter("name", name);
			    query1.setParameter("email", email);
			    query1.setParameter("city", city);
			    query1.setParameter("age", age);
			    query1.setParameter("address", address);

			    int result1 = query1.executeUpdate();
			    System.out.println("update Succesfully");

			    tx3.commit();
			    s3.close();
			case 4:

			    System.out.print("Enter Customer Id to Delete : ");
			    int id1 = sc.nextInt();

			    Session s4 = sf.openSession();
			    Transaction tx4 = s4.beginTransaction();

			    String hq3 = "DELETE FROM customer WHERE id = :id";

			    MutationQuery query2 = s4.createNativeMutationQuery(hq3);

			    query2.setParameter("id", id1);

			    int result2 = query2.executeUpdate();
			    System.out.println("Delete Succesfully");

			    tx4.commit();
			    s4.close();
			case 5:
				System.out.println("Exit Successfully");
			}
		}
	}
}
