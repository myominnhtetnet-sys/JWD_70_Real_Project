package com.ui_test;

import java.util.Scanner;
import com.model_test.User_Bean;
import com.reposity_test.user_Reposity;

public class User_UI {
	
	user_Reposity userRepo;// get object
	Scanner sc = new Scanner(System.in);
	
	// Show message
	public void showMessage() {
		System.out.println("------Welcome-------");
		System.out.println("1. Create Acount.\n2 login");
		System.out.println();
		System.out.print("Chose Option : ");
		int option = sc.nextInt();
		
		switch(option) {
		case 1 : createUser();break;
		case 2 : loginUser();break;
		default : System.out.println("Exit System");
		}
	}
	
	// Login User
	public void loginUser() {
		System.out.print("Ender Your Id (UR_) : ");
		String id = sc.next();
		userRepo = new user_Reposity();
		User_Bean obj = userRepo.getByUserId(id);
		
		if(obj==null) {
			System.out.println("No There is no user.");
		}else {
			int i=userRepo.CheckInUser(obj.getId());
			if (i>0) {
				System.out.println("Welcome team Bro! "+obj.getUserName());
			} else {
				System.out.println("You already Login!\nlogOut(3) : ");
				int option= sc.nextInt();
				switch (option) {
				case 3:
					userRepo.CheckOutUser(obj.getId());
					showMessage();
					break;

				default:
					System.out.println(" - ");
					break;
				}
			}
		}
	}
	
	// Create User
	public  void createUser() {
		
		System.out.print("Enter Name : ");
		String name = sc.nextLine();
		
		System.out.print("Enter Gender : ");
		String gender = sc.next();
		
		User_Bean user = new User_Bean(name,gender,getUserId());
		userRepo =new user_Reposity();
		int userId = userRepo.insert_User(user);
		String id = userRepo.getUserId(userId);
		System.out.println("\nCreate Successfull!\n"+"\nYour ID : "+id);
		
	}
	
	// get User Id
	public String getUserId() {
		int rows=0;
		userRepo =new user_Reposity();
		rows = userRepo.getUserRoleCount();
		
		if(rows!=0) {
			return "UR"+(rows+1);
		}else {
			return "UR1";
		}
	}
}
