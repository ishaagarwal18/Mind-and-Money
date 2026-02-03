package MavenFX.src.main.java.com.tina.logic;

import java.sql.Connection;
import java.sql.DriverManager;

public class Connection_code {

    public static void main(String[] args) {
        Connection con=null;
        String URL="jdbc:mysql://localhost:3306/mindandmoney";
        String ID ="root";
        String pass="";
        String drivername="com.mysql.cj.jdbc.Driver";
        try{
            Class.forName(drivername);
            con= DriverManager.getConnection(URL, ID, pass);
            System.out.println("Connection success");
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
    }
}
