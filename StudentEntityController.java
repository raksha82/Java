package com.Student.Controller;
import com.Student.Entity.StudentEntity;
import com.Student.Service.StudentEntityService;
import java.util.Scanner;

public class StudentEntityController
{  
  static Scanner sc=new Scanner (System.in);

  public static void main (String[] args)
  {

            System.out.println("************************************");
            System.out.println("Welcome to Student Management System");
            System.out.println("************************************");
            System.out.println();
            System.out.println("List of Services");
            System.out.println("********************************");
            System.out.println("1.Add Student to database");
            System.out.println("2.View Student from database");
            System.out.println("3.Update the Student Details");
            System.out.println("4.Delete Student Data");
            System.out.println("5.End");
            System.out.println("********************************");
            System.out.println("Now select a option from the given list");
            int option = sc.nextInt();

            while(option > 0)
            {

                  if (option ==1)
                    { 
                    System.out.println("To add a new Student to Database , Please enter the Student Details one by one");
                    System.out.println("********************************");
                    System.out.println("Enter the Student id :");
                    int id=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter the Student name :");
                    String name=sc.nextLine();
                    System.out.println("Enter the Student age :");
                    int age=sc.nextInt();
                    System.out.println("Enter the Student Gender :");
                    String gender=sc.next();
                    System.out.println("Enter the Student Email :");
                    String email=sc.next();
                    sc.nextLine();
                    System.out.println("Enter the Student Last Name :");
                    String last_name=sc.nextLine();
                    StudentEntity s1=new StudentEntity (id , name , age , gender , email, last_name);
                    StudentEntityService.addStudent(s1);
                                System.out.println("************************************");
                                System.out.println("Do you want to perform any other service ?");
                                System.out.println("************************************");
                                System.out.println("Enter the option:");
                                option=sc.nextInt();
                               
    
                    }
                    
                    else if(option == 2)
                    {
                     System.out.println("Do you want to view all the student details or a particular student detail?");
                     System.out.println("Enter 1 for view all the student details");
                     System.out.println("Enter any number for view the particular student detail");
                     System.out.println("Enter the number :");
                     int view_number=sc.nextInt();
                     if(view_number == 1)
                     {
                       StudentEntityService.viewStudents();
                                                    System.out.println("************************************");
                                                    System.out.println("Do you want to perform any other service ?");
                                                    System.out.println("************************************");
                                System.out.println();
                                System.out.println("Enter the option:");
                                option=sc.nextInt();

                                                    
                     }

                     else
                     {
                       System.out.println("Enter the Student id :");
                       int s_id=sc.nextInt();
                       StudentEntityService.viewStudent(s_id);
                       System.out.println("************************************");
                                                    System.out.println("Do you want to perform any other service ?");
                                System.out.println("Enter the option:");
                                option=sc.nextInt();
                                                    
                     }
                    }

                    else if (option == 3)
                    {
                      System.out.println("Enter the Student id to update");
                      int st_id=sc.nextInt();
                      sc.nextLine();
                      System.out.println("What do you want to update ?");
                      System.out.println("1.Student Name");
                      System.out.println("2.Age"); 
                      System.out.println("3.Gender");
                      System.out.println("4.Email");
                      System.out.println("5.Last Name");
                      System.out.println("Select the option from here");
                      int opt=sc.nextInt();
                      sc.nextLine();
                      switch(opt)
                      {
                       case 1:
                            
                            System.out.println("Enter the name to update:");
                            String name=sc.nextLine();
                            StudentEntityService.updateStudentName(st_id,name);
                            break;
                       case 2:
                            
                            System.out.println("Enter the age to update:");
                            int age=sc.nextInt();
                            StudentEntityService.updateStudentAge(st_id,age);
                            break;

                       case 3:
                            
                            System.out.println("Enter the gender to update:");
                            String gender=sc.nextLine();
                            StudentEntityService.updateStudentGender(st_id,gender);
                            break;
                      case 4:
                            
                            System.out.println("Enter the Email to update:");
                            String email=sc.nextLine();
                            StudentEntityService.updateStudentEmail(st_id,email);
                            break;

                      case 5:
                            
                            System.out.println("Enter the Lastname to update:");
                            String last_name=sc.nextLine();
                            StudentEntityService.updateStudentLastName(st_id,last_name);
                            break;

                      default:
                           System.out.println("Invalid Option");
                            
                      }
                                                    System.out.println("************************************");
                                                    System.out.println("Do you want to perform any other service ?");
                                                    System.out.println("************************************");
                                                    System.out.println();
                                System.out.println("Enter the right option:");
                                option=sc.nextInt();
                                                    
  
}

                    else if (option == 4)
                    {
                    System.out.println("Enter the Student id to delete");
                    int delete_id=sc.nextInt();
                    StudentEntityService.deleteStudent(delete_id);
                                System.out.println("************************************");
                                System.out.println("Do you want to perform any other service ?");
                                System.out.println("************************************");
                                System.out.println("Enter the option:");
                                option=sc.nextInt();
                                               
                    }

                     else if (option==5)
                    {
                     System.out.println("Thank you");          
                     break;
                    }

                    else
                     {
                         System.out.println("Select the valid option");
                         System.out.println("Enter the right option:");
                         option=sc.nextInt();
                   }

            }


  }
}
