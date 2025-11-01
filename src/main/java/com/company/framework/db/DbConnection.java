package com.company.framework.db;

import com.company.framework.utils.ConfigReader;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {
    public static Connection conn;

    public Connection getConnetion(){
    if(conn==null){

        try{
            conn = DriverManager.getConnection(ConfigReader.get("db.url"),ConfigReader.get("db.user"),ConfigReader.get("db.pass"));
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
        return conn;
    }

}
