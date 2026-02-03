package com.tina.logic;

import java.sql.*;

public class Query {
    Connection con=null;
    Query(Connection con)
    {
        this.con=con;
    }
    void insert_Signup(String fname,String lname, String email,String username,String password)
    {
        String sql="Insert into user(username,FirstName,LastName,email,password) values("+username+","+fname+","+lname+","+email+","+password+")";
    }
    void Statement(String sql) throws SQLException
    {
        PreparedStatement pst=con.prepareStatement(sql);
        pst.executeUpdate();
    }
    void Journal_input()
    {

    }
    void Journal_title() throws SQLException {
        String sql="Select title from journal where journalID=? AND UserID=?";
        PreparedStatement pst=con.prepareStatement(sql);
        ResultSet rs=pst.executeQuery();
//        pst.setString(1,);
    }
}