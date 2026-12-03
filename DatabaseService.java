package com.Student.DBService;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.Student.Entity.StudentEntity;
import com.Student.database.DatabaseConnection;

public class DatabaseService
{
   public static void addStudentDB(StudentEntity s)
   {
     try
     {
            Connection con = DatabaseConnection.getPSQLConnection();
            String sql="insert into student values (? , ? , ? , ? , ? , ?);";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setInt(1 , s.getId());
            stmt.setString(2 , s.getName());
            stmt.setInt(3 , s.getAge());
            stmt.setString(4 , s.getGender());
            stmt.setString(5 , s.getEmail());
            stmt.setString(6 , s.getLastName());

             int rows = stmt.executeUpdate();
             System.out.println(" student data inserted successfully.");

            stmt.close();
            con.close();


     }
     catch(Exception e)
         {
          
          e.printStackTrace();
         }
     
     
   }


    public static void deleteStudentDB(int id)
    {
     try
         {
                Connection con = DatabaseConnection.getPSQLConnection();
                String sql="delete from student where id = ? ";
                PreparedStatement stmt = con.prepareStatement(sql);
                stmt.setInt(1,id);

                 int rows = stmt.executeUpdate();
                 System.out.println(" student data deleted successfully.");

                stmt.close();
                con.close();


         }
         catch(Exception e)
             {
              e.printStackTrace();
             }
    }


            public static void viewStudentsDB()
            {
            try
                     {
                            Connection con = DatabaseConnection.getPSQLConnection();
                            String sql="select * from student";
                            PreparedStatement stmt = con.prepareStatement(sql);
                           

                             ResultSet rs = stmt.executeQuery();
                             System.out.println("****************************");
                             System.out.println("Details of Students");
                             System.out.println("****************************");
                             while(rs.next())
                             {
                                System.out.println("Student ID :"+rs.getInt("id") +
                                               "\nStudent Name :"+rs.getString("name")+
                                               "\nStudent Age :"+rs.getInt("age") +
                                               "\nStudent Gender :"+rs.getString("gender")+
                                                "\nStudent Email :"+rs.getString("email")+
                                                "\nStudent Lastname :"+rs.getString("last_name"));

                                System.out.println();
                                System.out.println();
                             }

                            stmt.close();
                            con.close();
                     }
                     catch(Exception e)
                         {
                          e.printStackTrace();
                         }
            }

public static void viewStudentDB(int id)
    {
     try
         {
                Connection con = DatabaseConnection.getPSQLConnection();
                String sql="select * from student where id = ? ";
                PreparedStatement stmt = con.prepareStatement(sql);
                stmt.setInt(1,id);

                 ResultSet rs = stmt.executeQuery();
                 System.out.println("****************************");
                 System.out.println("Details of Student no :" +id);
                 System.out.println("****************************");
                 if(rs.next())
                 {
                    System.out.println("Student ID :"+rs.getInt("id") +
                                   "\nStudent Name :"+rs.getString("name")+
                                   "\nStudent Age :"+rs.getInt("age") +
                                   "\nStudent Gender :"+rs.getString("gender")+
                                    "\nStudent Email :"+rs.getString("email")+
                                    "\nStudent Lastname :"+rs.getString("last_name"));
                 }
                 else
                 {
                    System.out.println("Student ID not found");
                 }

                stmt.close();
                con.close();
         }
         catch(Exception e)
             {
              e.printStackTrace();
             }
    }


    public static void updateStudentNameDB(int id , String name)
    {
      try
         {
                Connection con = DatabaseConnection.getPSQLConnection();
                String sql="update student set name = ? where id = ?;";
                PreparedStatement stmt = con.prepareStatement(sql);
                stmt.setString(1 , name);
                stmt.setInt(2 , id);

                 int rows = stmt.executeUpdate();
                 if (rows > 0)
                    {
                        System.out.println("Student name updated successfully.");
                    }
                    else
                    {
                        System.out.println("Student ID not found.");
                    }

                stmt.close();
                con.close();


         }
         catch(Exception e)
             {
              e.printStackTrace();
             }
         
    }


    public static void updateStudentAgeDB(int id , int age)
    {
      try
         {
                Connection con = DatabaseConnection.getPSQLConnection();
                String sql="update student set age = ? where id = ?;";
                PreparedStatement stmt = con.prepareStatement(sql);
                stmt.setInt(1 , age);
                stmt.setInt(2 , id);

                 int rows = stmt.executeUpdate();
                 if (rows > 0)
                    {
                        System.out.println("Student age updated successfully.");
                    }
                    else
                    {
                        System.out.println("Student ID not found.");
                    }

                stmt.close();
                con.close();


         }
         catch(Exception e)
             {
              e.printStackTrace();
             }
         
    }


    public static void updateStudentGenderDB(int id , String gender)
    {
      try
         {
                Connection con = DatabaseConnection.getPSQLConnection();
                String sql="update student set gender = ? where id = ?;";
                PreparedStatement stmt = con.prepareStatement(sql);
                stmt.setString(1 , gender);
                stmt.setInt(2 , id);

                 int rows = stmt.executeUpdate();
                 if (rows > 0)
                    {
                        System.out.println("Student gender updated successfully.");
                    }
                    else
                    {
                        System.out.println("Student ID not found.");
                    }
                 

                stmt.close();
                con.close();


         }
         catch(Exception e)
             {
              e.printStackTrace();
             }
         
    }


    public static void updateStudentEmailDB(int id , String email)
    {
      try
         {
                Connection con = DatabaseConnection.getPSQLConnection();
                String sql="update student set email = ? where id = ?;";
                PreparedStatement stmt = con.prepareStatement(sql);
                stmt.setString(1 , email);
                stmt.setInt(2 , id);

                 int rows = stmt.executeUpdate();
                 if (rows > 0)
                    {
                        System.out.println("Student email updated successfully.");
                    }
                    else
                    {
                        System.out.println("Student ID not found.");
                    }
               

                stmt.close();
                con.close();


         }
         catch(Exception e)
             {
              e.printStackTrace();
             }
         
    }

    public static void updateStudentLastNameDB(int id , String lastname)
    {
      try
         {
                Connection con = DatabaseConnection.getPSQLConnection();
                String sql="update student set last_name = ? where id = ?;";
                PreparedStatement stmt = con.prepareStatement(sql);
                stmt.setString(1 , lastname);
                stmt.setInt(2 , id);

                 int rows = stmt.executeUpdate();
                 if (rows > 0)
                    {
                        System.out.println("Student lastname updated successfully.");
                    }
                    else
                    {
                        System.out.println("Student ID not found.");
                    }


                stmt.close();
                con.close();


         }
         catch(Exception e)
             {
              e.printStackTrace();
             }
         
    }



}
