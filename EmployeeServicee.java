package com.payilagam.service;
import com.payilagam.entity.EmployeeEntityy;
import java.util.ArrayList;

public class EmployeeServicee
{

static ArrayList<EmployeeEntityy> list = new ArrayList();

//Add new Employee
public static boolean addEmployee(EmployeeEntityy employee){ 
    boolean isAdded = list.add(employee);
    return isAdded;
}

//View All Employee
public static void viewEmployee(){
    System.out.println(list);
}

//Get Employee by ID
public EmployeeEntityy viewEmployee(int id){

    for(int i = 0;i < list.size(); i++)
    {
     if(list.get(i).getId() == id){
        return list.get(i);
        }   
    }
    return null;  
}

//Get Employee by Name
public ArrayList<EmployeeEntityy> viewEmployeeByName(String name){
//        empentityobj.getName()
//        StringObj.equals(StringObj);

    ArrayList<EmployeeEntityy> al = new ArrayList();
    for(int i = 0;i < list.size();i++){
        if(list.get(i).getName().equals(name)) {
              al.add(list.get(i));
        }
    }
    return al;
}

//Remove employee task

//Update employee
public void updateEmployee(EmployeeEntityy employee){
    for(EmployeeEntityy emp : list){
        if(emp.getId() == employee.getId()){
            emp.setName(employee.getName());
            emp.setDept(employee.getDept());
            emp.setSalary(employee.getSalary());
        }
    }
}




                  



}
