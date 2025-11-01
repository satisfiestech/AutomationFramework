package com.company.tests.db;

import com.company.framework.db.DBUtils;
import com.company.framework.utils.LoggerUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.sql.ResultSet;
import java.sql.SQLException;

public class DBValidationTest {

    @Test
    public void verifyUserInDB() throws SQLException {
        ResultSet rs = DBUtils.executeQuery("SELECT * FROM USERS where user='admin'");
        Assert.assertTrue(rs.next());
        LoggerUtils.get("database validation successful");
    }
}
