import java.sql.*;

public class JDBC1 {
    public static void main(String[] args) throws Exception {
        String URL = "jdbc:mysql://localhost:3306/student";
        String ID = "root";
        String password = "";
        Connection con = null;
        String Drivername = "com.mysql.cj.jdbc.Driver";

        try {
            Class.forName(Drivername);
            con = DriverManager.getConnection(URL, ID, password);
            System.out.println("Connection Success...!!!");
        } catch (Exception e) {
            System.out.println("Connection failed...!!!");
            System.out.println("Reason: " + e);
            return;
        }

        Statement st = con.createStatement();

        // SQL update/delete example (only one should be active at a time)
        // String sql = "Update studentinfo set Sname = 'Vivek' where rollNo = 3";
        // String sql = "Update studentinfo set Sname = 'Vivek', mobile = 1234567890 where rollNo = 3";
        // String sql = "Update studentinfo set mobile = 1234567890 where rollNo = 3 AND Sname = 'Vivek'";
        // String sql = "Update studentinfo set mobile = 6767425267";
        // String sql = "Delete from studentinfo where rollNo = 2";
        String sql = "Delete from studentinfo where rollNo = 3 AND Sname = 'Vivek'";

        int r = st.executeUpdate(sql); // for insert, update, delete only

        if (r > 0) {
            System.out.println("Updated successfully!");
        } else {
            System.out.println("Updation failed!");
        }

        // SQL select example
        // String sql = "select * from studentinfo";
        sql = "select * from studentinfo where rollNo = 1";
        ResultSet rs = st.executeQuery(sql);

        while (rs.next()) {
            System.out.println("Roll No = " + rs.getInt(1));
            System.out.println("Name = " + rs.getString("Sname"));
            System.out.println("Mobile = " + rs.getLong(3));
        }

        // Notes:
        // create statement
        // prepare statement
        // callable statement
        // executeUpdate(sql) → for insert, update, delete only
    }
}
