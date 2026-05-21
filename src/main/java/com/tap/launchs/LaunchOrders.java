package com.tap.launchs;

import java.util.List;
import java.util.Scanner;

import com.tap.daoimpl.OdersDaoImpl;
import com.tap.models.Orders;

public class LaunchOrders {
	public static Scanner sc = new Scanner(System.in);

	public static void addingOders() {
		System.out.println("Entre the order_id");
		int order_id = sc.nextInt();
		System.out.println("Entre the user_id");
		int user_id = sc.nextInt();
		System.out.println("Entre the restaurent_id");
		int restaurent_id = sc.nextInt();
		System.out.println("Entre the total Amount");
		int totalamount = sc.nextInt();
		sc.nextLine();
		System.out.println("Emter the Address");
		String address = sc.nextLine();

		System.out.println("Entre the Payment Method");
		String paymentmethod = sc.nextLine();
		System.out.println("Enter the status");
		String status = sc.nextLine();
		Orders order = new Orders(order_id, user_id, restaurent_id, totalamount, address, paymentmethod, status);
		OdersDaoImpl ordersdaoimpl = new OdersDaoImpl();
		int res = ordersdaoimpl.addOrders(order);
		System.out.println(res);

	}

	public static void getOrders() {
		System.out.println("Enter the order_id");
		int id = sc.nextInt();
		OdersDaoImpl orderdaoimpl = new OdersDaoImpl();
		Orders order = orderdaoimpl.getorders(id);
		System.out.println(order);

	}

	public static void updateOrder() {
		System.out.println("Enter the id");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the updated address");
		String address = sc.nextLine();
		OdersDaoImpl oderdaoimpl = new OdersDaoImpl();
		Orders order = oderdaoimpl.getorders(id);
		order.setAddress(address);
		System.out.println(order);
		oderdaoimpl.updateOrder(order);
		Orders order1 = oderdaoimpl.getorders(id);
		System.out.println(order1);

	}

	public static void Delete() {
		System.out.println("Enter the id");
		int id = sc.nextInt();
		OdersDaoImpl orderdaoimpl = new OdersDaoImpl();
		orderdaoimpl.deleteOrder(id);
	}

	public static void allorders() {
		OdersDaoImpl orderdaoimpl = new OdersDaoImpl();
		List<Orders> list = orderdaoimpl.getAllOrders();
		for (Orders list1 : list) {
			System.out.println(list1);

		}
	}
	public static void show() {
		System.out.println("=========orders========");
		System.out.println("1.Insert Items");
		
		System.out.println("2.GetDetails");
		
		System.out.println("3.Update Detaisl");
		System.out.println("4.Delete Details");
		System.out.println("5.All Items");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int choice=0;
		do {
			show();
			System.out.println("Enter your choice");
			choice=sc.nextInt();

			switch(choice) {
			case 1:addingOders(); break;
			case 2:getOrders(); break;
			case 3:updateOrder(); break;
			case 4:Delete(); break;
			case 5:allorders(); break;
			case 0:System.out.println("Bye"); break;
			default:System.out.println("Enter the vlaid option");
			}


		}
		while(choice!=0);




	}

}
