package application;

import java.util.Date;
import entities.Order;
import entities.enums.OrderStatus;

public class Program {

	public static void main(String[] args) {
	
		Order order = new Order(1089, new Date(), OrderStatus.PENDING_PAYMENT);

		System.out.println(order);
		
		OrderStatus so1 = OrderStatus.DELIVERED;
		
		OrderStatus so2 = OrderStatus.valueOf("DELIVERED");
		
		System.out.println(so1);
		System.out.println(so2);
	}

}
