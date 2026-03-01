package com.Kodnest.ProductManagementCRUD;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class HibernateApp {
	
	SessionFactory sessionFactory;
	Scanner sc = new Scanner(System.in);

	public HibernateApp() {
		sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
	}
	
	public void addProduct() {
		System.out.println("Enter product name, product price, product stock, product description and product image url");
		Product product = new Product(sc.next(), sc.nextInt(), sc.nextInt(), sc.next(), sc.next());
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		session.persist(product);
		transaction.commit();
		session.close();
	}
	
	public void getProduct() {
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter the product id to fetch the product ");
		Product product = session.get(Product.class, sc.nextInt()); 
		if(product != null) {
			System.out.println(product);
		}
		else {
			System.out.println("Product not found");
		}
		transaction.commit();
		session.close();
	}
	
	public void removeProduct() {
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter the product id to be deleted ");
		int pid = sc.nextInt();
		Product product = session.get(Product.class, pid); 
		if(product != null) {
			session.remove(product);
			System.out.println("Product with product id " + product.getPid() + " has been deleted successfully");
		}
		else {
			System.out.println("Product not found");
		}
		transaction.commit();
		session.close();
	}
	
	public void updateProduct() {
		Session session = sessionFactory.openSession();
		Transaction transaction = session.beginTransaction();
		System.out.println("Enter the product id to be updated ");
		int pid = sc.nextInt();
		Product product = session.get(Product.class, pid);
		if(product != null) {
			while(true) {
				System.out.println("Press 1 to update product name");
				System.out.println("Press 2 to update product price");
				System.out.println("Press 3 to update product stock");
				System.out.println("Press 4 to update product description");
				System.out.println("Press 5 to update product image url");
				System.out.println("Press 6 to update and close");
				
				int choice = sc.nextInt();
				if(choice == 6) {
					break;
				}
				switch(choice) {
				case 1 -> {
						System.out.println("Enter new name");
						product.setProductName(sc.next());
					}
				case 2 -> {
						System.out.println("Enter new price");
						product.setProductPrice(sc.nextInt());
					}
				case 3 -> {
						System.out.println("Enter new stock");
						product.setProductStock(sc.nextInt());
					}
				case 4 -> {
						System.out.println("Enter new description");
						product.setDescription(sc.next());
					}
				case 5 -> {
						System.out.println("Enter new Image URL");
						product.setProductImageURL(sc.next());
					}
				case 6 -> {
						System.out.println("Update and close resources");
						product.setProductStock(sc.nextInt());
					}
				}
			}
			session.persist(product);
		}
		else {
			System.out.println("Product not found");
		}
		transaction.commit();
		session.close();
	}
	
	public void resourceCleaner() {
		if(sessionFactory != null) {
			sessionFactory.close();
		}
	}
}