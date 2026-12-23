package com.payilagam.controller;
import com.payilagam.entity.EmployeeEntityy;
import com.payilagam.service.EmployeeServicee;
import java.io.File;
import java.io.IOException;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.util.Scanner;
import com.payilagam.db.DB_Connection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
//pic
public class EmployeeControllerr
{

public static void main(String[] args)
{

    Scanner sc = new Scanner(System.in);

    System.out.println("1.Add Employee");
    System.out.println("2.View All Employee");
    System.out.println("3.View Employee By ID");
    System.out.println("4.Exit");
    System.out.print("Enter your option : ");
  
    int option = sc.nextInt();
    System.out.println("option => "+option);

 while(option != 4){
 if(option == 1){

    System.out.println("Enter ID: ");
    int id = sc.nextInt();

//    System.out.println("Enter Name: ");
//    String name = sc.next();
//
//    System.out.println("Enter Dept: ");
//    String dept = sc.next();
//
//    System.out.println("Enter Salary: ");
//    int salary = sc.nextInt();

   try{
    Connection con = DB_Connection.getPSQLConnection();
    String query = "delete from employee where id = ?";

    PreparedStatement ps = con.prepareStatement(query);
    ps.setInt(1,id);
   
    int i = ps.executeUpdate();
    System.out.println(i);
    
    }catch(SQLException sql){
        sql.printStackTrace();
    }
    

    
    
//    EmployeeEntity employee = new EmployeeEntity(id,name,dept,salary);
//    EmployeeService.addEmployee(employee);
//    EmployeeService.viewEmployee();


    }else if(option == 2){
        EmployeeServicee.viewEmployee();
    }


    System.out.println("1.Add Employee");
    System.out.println("2.View All Employee");
    System.out.println("3.View Employee By ID");
    System.out.println("4.Exit");
    System.out.print("Enter your option : ");
  
    option = sc.nextInt();
    System.out.println("option => "+option);

    }










// EmployeeService service = new EmployeeService();
//
//    File note = new File
//            ("/home/vijay/Documents/prp6/html_css/java-project/ems/empData1.txt");
//    try{
//        FileWriter pen = new FileWriter(note,true);
//        BufferedWriter writer = new BufferedWriter(pen);
//        writer.write("ghi");
//        writer.write("jkl");
//        writer.close();
//    }catch(IOException io){
//         System.out.println("io exception");
//    }
//    
    
    
//    try{
//         FileReader reader = new FileReader(note);
//        
//         BufferedReader br = new BufferedReader(reader);
//
//           String line = br.readLine();
//           line = br.readLine();
//
//            while(line != null){
//               String s = line;
//               String[] words = s.split(",");
//               int id = Integer.parseInt(words[0]);
//               String name = words[1];
//               String dept = words[2];
//               int salary = Integer.parseInt(words[3]);
//               
//               EmployeeEntity employee = 
//                            new EmployeeEntity(id,name,dept,salary);
//                service.addEmployee(employee);
//               line = br.readLine();
//            }
//
//    }catch(FileNotFoundException fnf){
//        System.out.println("file not found");
//    }catch(IOException io){
//         System.out.println("io exception");
//    }
   
   
//    service.addEmployee(employee1);
//    service.addEmployee(employee2);
//    
//    service.viewEmployee();
//    EmployeeEntity emp = service.viewEmployee(2);
//    System.out.println(emp);
//    EmployeeEntity updateEmp = new EmployeeEntity(2,"Niju","develop",30000);
//    service.viewEmployee();
//    service.updateEmployee(new EmployeeEntity(2,"Niju","develop",30000));
//    service.viewEmployee();

   
}



}
