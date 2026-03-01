package com.Kodnest.ProductManagementCRUD;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        @SuppressWarnings("resource")
		Scanner sc = new Scanner(System.in);
    	while(true) {
    		HibernateApp app = new HibernateApp();
        	System.out.println("Press 1 to add the product");
        	System.out.println("Press 2 to get the product");
        	System.out.println("Press 3 to remove the product");
        	System.out.println("Press 4 to update the product");
        	System.out.println("Press 5 to exit");
        	int choice = sc.nextInt();
        	
        	switch(choice) {
        		case 1 -> {
        			app.addProduct();
        		}
        		case 2 -> {
        			app.getProduct();
        		}
        		case 3 -> {
        			app.removeProduct();
        		}
        		case 4 -> {
        			app.updateProduct();
        		}
        		case 5 -> {
        			app.resourceCleaner();
        			return;
        		}
        	}
    	}
    }
}
