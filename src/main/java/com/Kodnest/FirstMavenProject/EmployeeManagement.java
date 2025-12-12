package com.Kodnest.FirstMavenProject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class EmployeeManagement {
	   Scanner scan = new Scanner(System.in);
	   Connection con = null;
	   String dPath = "com.mysql.cj.jdbc.Driver";
	   String url = "jdbc:mysql://localhost:3306/teacher";
	   String user = "root";
	   String password = "Teju@42";


	   public EmployeeManagement() {
		   try {
		   Class.forName(dPath);
		   con=DriverManager.getConnection(url,user,password);
		   
		   }
		   catch (Exception e) {
			   e.printStackTrace();
		   }
	   }
	   
	   void getEmployeeById(int id) {
		   PreparedStatement ps = null;
		   ResultSet rs = null;
		   try {
			   String sql = "select * from teacher.employees where id=?";
			   ps=con.prepareStatement(sql);
			   ps.setInt(1, id);
			   rs=ps.executeQuery();
			   while(rs.next()) {
				   System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getString(5)+" "+rs.getString(2)+" ");
			   }
		   }
		   catch (Exception e) {
			   e.printStackTrace();
			   
		   }
		   finally {
			   try {
				   ps.close();
				   rs.close();
				   
			   }
			   catch (Exception e) {
				   e.printStackTrace();   
			   }
		   }
	   }
	   
	   void getAllEmployee() {
		   PreparedStatement ps = null;
		   ResultSet rs = null;
		   try {
			   String sql = "select * from teacher.employees";
			   ps=con.prepareStatement(sql);
			   rs=ps.executeQuery();
			   while(rs.next()) {
				   System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getString(4)+" "+rs.getString(5)+" "+rs.getString(2)+" ");
			   }
		   }
		   catch (Exception e) {
			   e.printStackTrace();
			   
		   }
		   finally {
			   try {
				   ps.close();
				   rs.close();
				   
			   }
			   catch (Exception e) {
				   e.printStackTrace();   
			   }
		   }
		   
	   }
	   
	   void addEmployee(int id, String name, String salary, String phone, String email, String type) {
		   
	   }
	   
	   void updateEmployee(int id) {
		 
	   }
	   
	   void deleteEmployee(int id) {
		   
	   }
}