package com.tap.launchs;
import java.util.List;
import java.util.Scanner;

import com.tap.daoimpl.MenuDaoimpl;
import com.tap.models.Menu;

public class LaunchMenu {
	public static Scanner sc = new Scanner(System.in);

	public static void addMenu() {
		System.out.println("Enter the Menu Id");
		int menuid = sc.nextInt();
		System.out.println("Enter the Restaurent id");
		int restaurant_id = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the Name");
		String name = sc.nextLine();
		System.out.println("Enter the Description");
		String description = sc.nextLine();
		System.out.println("Enter the Price");
		int price = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the Rating");
		int rating = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the image url");

		String image =sc.nextLine();
		System.out.println("Enter the type");
		String type = sc.nextLine();

		Boolean isAvailable = true;
		Menu menu = new Menu(menuid, restaurant_id, name, description, price, rating, image, type, isAvailable);
		MenuDaoimpl menudaoimpl = new MenuDaoimpl();
		int res = menudaoimpl.AddMenu(menu);
		System.out.println(res);

	}

	public static void getMenu() {
		System.out.println("Enter the id");
		int id = sc.nextInt();
		MenuDaoimpl menudaoimpl = new MenuDaoimpl();
		Menu menu = menudaoimpl.getMenus(id);
		System.out.println(menu);

	}

	public static void updateMenu() {

		System.out.println("Enter the id");
		int id = sc.nextInt();
		sc.nextLine();

		MenuDaoimpl menudaoimpl = new MenuDaoimpl();
		Menu menu = menudaoimpl.getMenus(id);
		System.out.println(menu);
		System.out.println("Enter the Rating");
		int rating = sc.nextInt();
		sc.nextLine();
		menu.setRating(rating);
		menudaoimpl.UpdateMenu(menu);
		Menu menu1 = menudaoimpl.getMenus(id);

		System.out.println(menu1);

	}

	public static void DeleteMenu() {
		System.out.println("Enter the id");
		int id = sc.nextInt();
		MenuDaoimpl menuDaoimpl = new MenuDaoimpl();
		Menu menu = menuDaoimpl.getMenus(id);
		System.out.println(menu);
		menuDaoimpl.DeleteMenu(id);

	}

	public static void dispalyAllList() {
		MenuDaoimpl menuDaoimpl = new MenuDaoimpl();
		List<Menu> allmenu = menuDaoimpl.allMenu();
		for (Menu items : allmenu) {
			System.out.println(items);
		}

	}

	public static void Show() {
		System.out.println("=========Menu Items=======");
		System.out.println("1.Insert Items");
		System.out.println("2.GetDetails");
		System.out.println("3.Update Detaisl");
		System.out.println("4.Delete Details");
		System.out.println("5.All Items");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int choice;
		do {
			Show();
			System.out.println("Entre your choice");
			choice = sc.nextInt();
			switch (choice) {
			case 1:
				addMenu();
				break;
			case 2:
				getMenu();
				break;
			case 3:
				updateMenu();
				break;
			case 4:
				DeleteMenu();
				break;
			case 5:
				dispalyAllList(); break;
			case 0:
				System.out.println("Bye");
				break;

			default:
				System.out.println("Enter the Correct number");

			}

		} while (choice != 0);

	}

}
