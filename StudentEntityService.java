package com.Student.Service;
import com.Student.Entity.StudentEntity;
import com.Student.DBService.DatabaseService;

public class StudentEntityService
{
   public static void addStudent (StudentEntity s)
   {
      DatabaseService.addStudentDB(s);
   } 

    public static void deleteStudent(int id)
    {
        DatabaseService.deleteStudentDB(id);
    }
    
    public static void viewStudents()
    {
        DatabaseService.viewStudentsDB();
    }

    public static void viewStudent(int id)
    {
        DatabaseService.viewStudentDB(id);
    }

    public static void updateStudentName(int id , String name)
    {
      DatabaseService.updateStudentNameDB(id,name);
    }

    public static void updateStudentAge(int id , int age)
    {
      DatabaseService.updateStudentAgeDB(id,age);
    }

    public static void updateStudentGender(int id , String gender)
    {
      DatabaseService.updateStudentGenderDB(id,gender);
    }

    public static void updateStudentEmail(int id , String email)
    {
      DatabaseService.updateStudentEmailDB(id,email);
    }

    public static void updateStudentLastName(int id , String lastname)
    {
      DatabaseService.updateStudentLastNameDB(id,lastname);
    }

}
