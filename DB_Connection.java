package com.payilagam.db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB_Connection{


public static Connection getPSQLConnection(){
    String url = "jdbc:postgresql://localhost:5432/ems";
    String user = "postgres";
    String pwd = "vijay";

    Connection con = null;
    try{
        con = DriverManager.getConnection(url,user,pwd);
        System.out.println("connected....");
    }catch(SQLException sql){
        sql.printStackTrace();
    }
    return con;
}



}
