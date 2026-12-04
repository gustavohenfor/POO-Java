import java.sql.Date;
import java.util.Scanner;

import entities.Order;
import entities.enums.OrderStatus;

public class Aula127 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);

		Order order = new Order(1080, new Date(1919-19-91), OrderStatus.PENDING_PAYMENT);
		
		System.out.println(order);
		
		OrderStatus os1 = OrderStatus.DEVILERED;
		
		System.out.println(os1);
		
		String tipo = sc.nextLine();
		OrderStatus os2 = OrderStatus.valueOf(tipo);
		System.out.println("STATUS :" +os2);
	}

}
