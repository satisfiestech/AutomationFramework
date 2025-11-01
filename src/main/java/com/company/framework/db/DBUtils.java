package com.company.framework.db;

import java.sql.ResultSet;

import static com.company.framework.db.DbConnection.conn;

public class DBUtils {
        ResultSet rs;
    public static ResultSet executeQuery(String query){
        try {
          rs = conn.createStatement().executeQuery(query);
        }
        catch(Exception e){
            e.printStackTrace();
        }
        return rs;
    }
}
