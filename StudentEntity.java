package com.Student.Entity;

public class StudentEntity
{
   private int id;
   private String name;
   private int age;
   private String gender;
   private String email;
   private String last_name;


   public StudentEntity (int id , String name , int age , String gender , String email , String last_name)
   {
        this.id = id;
        this.name=name;
        this.age=age;
        this.gender = gender;
        this.email=email;
        this.last_name=last_name;
   }

    public int getId()
    {
        return id;
    }

    public void setId(int id)
    {
        this.id=id;
    }

    public String getName()
    {
        return name;
    }

    public void setId(String name)
    {
        this.name=name;
    }

    public int getAge()
    {
        return age;
    }

    public void setAge(int age)
    {
        this.age=age;
    }

    public String getGender()
    {
        return gender;
    }

    public void setGender(String gender)
    {
        this.gender=gender;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email=email;
    }

    public String getLastName()
    {
        return last_name;
    }

    public void setLastName(String last_name)
    {
        this.last_name=last_name;
    }

    @Override
    public String toString()
    {
        return  "Student Id :"+id+" , "+
                "\nStudent Name :"+name+" , "+
                "\nStudent Age :"+age+" , "+
                "\nStudent Gender :"+gender+" , "+
                "\nStudent Email :"+email+" , "+
                "\nStudent LastName :"+last_name;
    }
    
}
