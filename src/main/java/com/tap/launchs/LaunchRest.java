package com.tap.launchs;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

import com.tap.daoimpl.Restaurentdaoimpl;
import com.tap.models.Restaurent;

public class LaunchRest {
	public static Scanner sc = new Scanner(System.in);

	public static void AddingRestaurents() {
		System.out.println("Enter the Restaurentid");
		int id = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the name of the Restaurent");
		String name = sc.nextLine();
		System.out.println("Enter the AdminId");
		int adminid = sc.nextInt();
		sc.nextLine();
		System.out.println("Enter the Address");
		String address = sc.nextLine();
		System.out.println("Entre the cuisine Brief");
		String cuisine = sc.nextLine();
		System.out.println("Enter the Rating");
		int rating = sc.nextInt();
		sc.nextLine();
		LocalDateTime eta = LocalDateTime.now().plusMinutes(20);
		System.out.println("Entre the image url");
		String image_url=sc.nextLine();
	
		
		Boolean isAvailable = true;

		Restaurent restaurent = new Restaurent(id, name, adminid, address, cuisine, rating, eta,image_url, isAvailable);

		Restaurentdaoimpl restdaoimpl = new Restaurentdaoimpl();
		int res = restdaoimpl.addRestaurent(restaurent);
		System.out.println(res);

	}

	public static void getRestaurent() {
		System.out.println("Enter the Restaurent_id");
		int id = sc.nextInt();
		Restaurentdaoimpl restdaoimpl = new Restaurentdaoimpl();
		Restaurent rest = restdaoimpl.getRestaurents(id);
		System.out.println(rest);

	}

	public static void updateRestaurent() {
		System.out.println("Enter the Restaurent Id");
		int id = sc.nextInt();
		Restaurentdaoimpl restdaoimpl = new Restaurentdaoimpl();
		Restaurent rest = restdaoimpl.getRestaurents(id);
		System.out.println(rest);
		System.out.println("\nEnter the Updated rating");
		int urating = sc.nextInt();
		rest.setRating(urating);
		rest.setImage_url("https://media.istockphoto.com/id/1829241109/photo/enjoying-a-brunch-together.jpg?s=612x612&w=0&k=20&c=9awLLRMBLeiYsrXrkgzkoscVU_3RoVwl_HA-OT-srjQ=");
		LocalDateTime ueta = LocalDateTime.now().plusMinutes(20);
		rest.setEta(ueta);
		restdaoimpl.updateRestaurents(rest);
		Restaurent rest1 = restdaoimpl.getRestaurents(id);

		System.out.println(rest1);

	}

	public static void DeleteRestaurents() {
		System.out.println("Enter the restaurent id to delete");
		int id = sc.nextInt();
		Restaurentdaoimpl restdaoimpl = new Restaurentdaoimpl();
		restdaoimpl.getRestaurents(id);
		Restaurent rest = restdaoimpl.getRestaurents(id);
		System.out.println("Before Deleting" + rest);
		restdaoimpl.deleteRestaurents(id);

		Restaurent rest1 = restdaoimpl.getRestaurents(id);
		System.out.println("After Deleting" + rest1);

	}

	public static void AllRestaurents() {

		Restaurentdaoimpl restdaoimpl = new Restaurentdaoimpl();
		List<Restaurent> allrest = restdaoimpl.allRestaurents();
		for (Restaurent rest : allrest) {
			System.out.println(rest);
		}

	}

	public static void Show() {
		System.out.println("\n===============Restaurent MAnagement System==========");
		System.out.println("1.Add Resaturents");
		System.out.println("2.Get Restaurent");
		System.out.println("3.Update Restaurent");
		System.out.println("4.Delete Restaurent");
		System.out.println("5.AllRestaurents");

	}

	public static void main(String[] args) {
		int choice;
		do {
			Show();
			System.out.println("Enter Choice");
			choice = sc.nextInt();
			switch (choice) {
			case 1:
				AddingRestaurents();
				break;
			case 2:
				getRestaurent();
				break;
			case 3:
				updateRestaurent();
				break;
			case 4:
				DeleteRestaurents();
				;
				break;
			case 5:
				AllRestaurents();
				break;
			case 0:
				System.out.println("Bye!");
				break;
			default:
				System.out.println("Enter valid option");

			}

		} while (choice != 0);

	}

}
