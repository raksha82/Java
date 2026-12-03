package com.Student.database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection{


public static Connection getPSQLConnection(){
    String url = "jdbc:postgresql://localhost:5432/student_db";
    String user = "postgres";
    String pwd = "rakshaPOSTGRES";

    Connection con = null;
    try{
        con = DriverManager.getConnection(url,user,pwd);
        System.out.println("connected with Database....");
    }catch(SQLException sql){
        sql.printStackTrace();
    }
    return con;
}

}
