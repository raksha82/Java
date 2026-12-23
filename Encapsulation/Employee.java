class EmployeeDetails
{
 
    private int id;
    private String name;
    private double salary;
    
    public void setDetails(int id , String name , double salary)
    {
       this.id = id;
       this.name =name;
       this.salary = salary;
    }
    
    public void display()
    {
       System.out.println("Employee Name:"+name);
       System.out.println("Employee Id:"+id);
       System.out.println("Employee Salary:"+salary);
       
    }

}


public class Employee
{

public static void main(String[] args)
{
   EmployeeDetails e1=new EmployeeDetails();
   e1.setDetails(101 , "John" , 34000.50);
   e1.display();
   
   System.out.println();
   
   EmployeeDetails e2=new EmployeeDetails();
   e2.setDetails(102 , "Neil Armstrong" , 18000);
   e2.display();
   
   
}
}
