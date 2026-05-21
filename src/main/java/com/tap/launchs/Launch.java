package com.tap.launchs;
import java.util.List;
import java.util.Scanner;

import com.tap.daoimpl.UserDaoImpl;
import com.tap.models.User;

public class Launch {
	public static Scanner sc = new Scanner(System.in);

	public static void show() {
		System.out.println("\n =======USer Management System========");
		System.out.println("1.Add USer");
		System.out.println("2.Get USer");
		System.out.println("3.Update USer");
		System.out.println("4.Delete USer");
		System.out.println("5.Getall USers");

	}

	public static void addingUsers() {

		System.out.println("Enter the id");
		int id = sc.nextInt();
		sc.nextLine();

		System.out.println("Enter the username");
		String username = sc.nextLine();
		System.out.println("Enter the password");
		String password = sc.nextLine();
		System.out.println("Enter the email");
		String email = sc.nextLine();
		System.out.println("Enter the address");

		String address = sc.nextLine();
		System.out.println("Enter the phonenumber");
		String phonenumber = sc.nextLine();
		System.out.println("Enter the role");
		String role = sc.nextLine();

		User user = new User(id, username, password, email, address, phonenumber, role);

		UserDaoImpl userDaoimpl = new UserDaoImpl();
		int res = userDaoimpl.adduser(user);
		System.out.println(res);
	}

	public static void gettingusers() {

		System.out.println("Enter Id");
		int id = sc.nextInt();
		UserDaoImpl userdaoimpl = new UserDaoImpl();
		User user = userdaoimpl.getUser(id);
		System.out.println(user);

	}

	public static void updatingUser() {

		System.out.println("Enter Id");
		int id = sc.nextInt();
		UserDaoImpl userdaoimpl = new UserDaoImpl();
		User user = userdaoimpl.getUser(id);
		System.out.println(user);
		user.setPassword("alex18");
		user.setEmial("alex123@gmail.com");
		userdaoimpl.updateUser(user);

		User user1 = userdaoimpl.getUser(id);
		System.out.println(user1);

	}

	public static void deletUsers() {

		System.out.println("Enter the Id");
		int id = sc.nextInt();
		UserDaoImpl userDaoimpl = new UserDaoImpl();
		User user = userDaoimpl.getUser(id);
		System.out.println(user);
		userDaoimpl.deleteUser(id);
		User user1 = userDaoimpl.getUser(id);
		System.out.println(user1);

	}

	public static void getAllUsers() {
		UserDaoImpl userdaoimpl = new UserDaoImpl();
		List<User> allusers = userdaoimpl.getAllUsers();
		for (User user : allusers) {
			System.out.println(user);
		}

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		addingUsers();
//		getAllUsers();
		int choice;
		do {
			show();
			choice = sc.nextInt();
			sc.nextLine();
			switch (choice) {
			case 1:
				addingUsers();
				break;
			case 2:
				gettingusers();
				break;
			case 3:
				updatingUser();
				break;
			case 4:
				deletUsers();
				break;
			case 5:
				getAllUsers();
				break;
			case 0:
				System.out.println("Bye!");
				break;
			default:
				System.out.println("wrong Choice");

			}

		} while (choice != 0);

	}

}
