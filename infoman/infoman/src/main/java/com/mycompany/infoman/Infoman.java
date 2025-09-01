

package com.mycompany.infoman;

import java.sql.Connection;

public class Infoman {
            static Connection con;
         static Statement st;
         static ResultSet rs;
         
    public static void main(String[] args) {
        
    
      
    
    static String db;
    static String uname;
    static String pswd; 
            public void connectDB(){

       db = "1stSemSY2025_2026";

       uname="root";

       pswd="root";    

    try{   

        Class.forName("com.mysql.cj.jdbc.Driver");

        con = DriverManager.getConnection("jdbc:mysql://localhost:3306/"+ db +"?zeroDateTimeBehavior=convertToNull",uname,pswd);

        st = con.createStatement();  

        System.out.println("Connected");

    }catch (Exception ex) {

       System.out.println("Failed to Connect" + ex);

    }    
    }
}
