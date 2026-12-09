package Program.exercicios;

import java.sql.Date;
import java.util.Scanner;

import entities.enums.OrderStatus;
import entities.exercicios.Client;
import entities.exercicios.Order;
import entities.exercicios.OrderItem;
import entities.exercicios.Product;


public class Program {
	
	public static void main(String[] args) {
		
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter client data: ");
	
	System.out.print("First Name: ");
	String name = sc.next();
	System.out.print("Email: ");
	String email = sc.next();
	sc.nextLine();
	System.out.print("Birth Date: ");
	Date birthDate = Date.valueOf(sc.nextLine());
	
	Client client = new Client(name, email, birthDate);
	
	System.out.println("--------------------------------");

	System.out.println("Enter order data: ");
	
	System.out.print("Enter the Status: ");
	OrderStatus status = OrderStatus.valueOf(sc.next());
	System.out.print("How many items to this order? ");
	int n = sc.nextInt();
	
	for(int i=0;i<n;i++) {
		System.out.println("Enter #" + (i+1)+" item data: ");
		System.out.print("Product name: ");
		String nameP = sc.next();
		System.out.println("Product price: ");
		Double priceP = sc.nextDouble();
		System.out.println("Quantity: ");
		Integer quantity = sc.nextInt();
		
		Product product = new Product(nameP, priceP);
		
		OrderItem it = new OrderItem(quantity, priceP, product);
	}
	System.out.println(" ");
	System.out.println("ORDER SUMMARY RESUME");
	
	
			
	} 

}
