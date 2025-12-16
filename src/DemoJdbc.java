import java.sql.*;
public class DemoJdbc {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        /*
        import packages
        load and register
        connection create
        create statement
        execute statement
        process result
        close the connection
         */
        //2
        Class.forName("org.postgresql.Driver");
        //3
        String url="jdbc:postgresql://localhost:5432/demo";
        String uname="postgres";
        String password="8939";

        //insert
        //String sql="select sname from student where sid=1";
        //update
        //String sql="update student set sname='ronaldo' where sid=1";
        //prepared statement
        String sql="insert into student values (?,?,?)";
        Connection con=DriverManager.getConnection(url,uname,password);
        //Statement statement = con.createStatement();
        // statement.execute(sql);
        PreparedStatement ps=con.prepareStatement(sql);
       ps.setInt(1,2);
       ps.setString(2,"kousik");
       ps.setInt(3,58);
       ps.execute();
       /* ResultSet rs=statement.executeQuery(sql);
        rs.next();
        System.out.println(rs.getString("sname"));*/


    }
}
