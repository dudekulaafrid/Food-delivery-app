package com.tap.launchs;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.tap.daoimpl.OrderItemDaoImpl;
import com.tap.models.OrderItems;

public class LaunchOrderItem {
	static Scanner sc=new Scanner(System.in);
	
	public static void insertItems() {
		System.out.println("Enter the orderitem_id");
		int orderitem=sc.nextInt();
		System.out.println("Enter the orderid");
		int orderid=sc.nextInt();
		sc.nextLine();
		System.out.println("Enter Order item");
		String itemname=sc.nextLine();
		System.out.println("Enter the Quantity");
		int Qty=sc.nextInt();
		System.out.println("Entre the totalprice");
		double totalprice=sc.nextInt();
		
		OrderItems items=new OrderItems(orderitem,orderid,totalprice, itemname,Qty,totalprice);
		OrderItemDaoImpl impl=new OrderItemDaoImpl();
		int res=impl.addOrderItem(items);
		System.out.println(res);
		
	}
	public static void getOrderid() {
		System.out.println("Enter the orderitem_id");
		int orderitem=sc.nextInt();
		OrderItemDaoImpl impl=new OrderItemDaoImpl();
		OrderItems order=impl.getItems(orderitem);
		System.out.println(order);
		
	}
	public static void update() {
		System.out.println("Enter the orderitem_id");
		int orderitem=sc.nextInt();
		OrderItemDaoImpl impl=new OrderItemDaoImpl();
		OrderItems order= impl.getItems(orderitem);
		System.out.println(order);
		System.out.println("Enter the qty");
		int qty=sc.nextInt();
		System.out.println("Entre the totalprice");
		int totalprice=sc.nextInt();
		order.setQty(qty);
		order.setTotal_price(totalprice);
		
		impl.updateorderitem(order);
		
		OrderItems order2=impl.getItems(orderitem);
		System.out.println(order2);
		
		
		
		
	}
	public static void Delete() {
		System.out.println("Enter the orderid");
		int orderid=sc.nextInt();
		OrderItemDaoImpl impl=new OrderItemDaoImpl();
		impl.deleteorderitem(orderid);
		
	}
	public static void Allitems() {
		
		OrderItemDaoImpl impl=new OrderItemDaoImpl();
		List<OrderItems> listofitems= impl.allorderitems();
		
		for (OrderItems orderItems : listofitems) {
			System.out.println(orderItems);
			
		}
		
	}
	public static void show() {
		System.out.println("\n =======OrderItem========");
		System.out.println("1.Add USer");
		System.out.println("2.Get USer");
		System.out.println("3.Update USer");
		System.out.println("4.Delete USer");
		System.out.println("5.Getall USers");

	}

	public static void main(String[] args) {
		int choice=0;
		do {
			show();
			choice=sc.nextInt();
			switch(choice) {
			case 1:insertItems(); break;
			case 2:getOrderid();break;
			case 3:update();break;
			case 4:Delete();break;
			case 5: Allitems();break;
			case 0:System.out.println("Bye");break;
			default:System.out.println("Wrong Choice");
			}
		}while(choice!=0);

	}

}
