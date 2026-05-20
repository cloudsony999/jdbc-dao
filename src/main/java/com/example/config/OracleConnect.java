package com.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class OracleConnect {
//    static {
//        try {
//            Class <?>c=Class.forName("oracle.jdbc.OracleDriver");
//        } catch (ClassNotFoundException e) {
//            IO.println("not loaded.."+e);
//        }
//    }

    public static Connection   makeCon(){
        try {
            return DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:FREE","c##scott","tiger");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
