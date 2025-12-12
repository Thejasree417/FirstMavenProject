package com.Kodnest.FirstMavenProject;

import java.util.Scanner;

public class App {
  public static void main(String[] args) {
	  
	Scanner scan = new Scanner(System.in);
	EmployeeManagement employeeManagement = new EmployeeManagement();
	while(true) {
	System.out.println("CHOOSE THE OPERATION");
	System.out.println("1->getEmployeeById");
	System.out.println("2->getAllEmployees");
	System.out.println("3->addEmployee");
	System.out.println("4->updateEmployee");
	System.out.println("5->deleteEmployee");
	System.out.println("other -> Exit");
	int ch = scan.nextInt();
	switch (ch) {
	case 1:{
		System.out.println("Enter the id");
		int id = scan.nextInt();
		employeeManagement.getEmployeeById(id);
		break;
	}
	case 2 : {
		employeeManagement.getAllEmployee();
		break;
		
	}
	case 3: {
	   System.out.println("enter id,name,salary,phone,email,type");
	   int id = scan.nextInt();
	   String name = scan.next();
	   String salary = scan.next();
	   String phone = scan.next();
	   String email = scan.next();
	   String type = scan.next();
	   employeeManagement.addEmployee(id, name, salary, phone, email,type);
	}
	case 4: {
		System.out.println("Enter Employee id");
		int id = scan.nextInt();
		employeeManagement.updateEmployee(id);
		break;
	}
	
	case 5: {

		System.out.println("Enter Employee id");
		int id = scan.nextInt();
		employeeManagement.deleteEmployee(id);
		break;
	
	}
	default : {
		System.out.println("thank you");
		return;
	}
	}
	}
  }
  }
