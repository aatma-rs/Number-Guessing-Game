package JavaProject;

import java.sql.*;

public class JDBC {
    static String URL = "jdbc:mysql://localhost:3306/ngg_users";
    static String USERNAME = "root";
    static String PASSWORD = "password";
    int count = 0;
    String name;
    int score;

    public static void main(String[] args){
        
    }

    public void count() throws Exception{
        Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        
        Statement statement = conn.createStatement();

        ResultSet RS = statement.executeQuery("select userid from users");

        while(RS.next()){
            count++;
        }      

        statement.close();
    }

    public void add(int id, String name, int score) throws Exception{
        Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        
        PreparedStatement pstmt = conn.prepareStatement("insert into users values(?,?,?)");

        pstmt.setInt(1, id);
        pstmt.setString(2, name);
        pstmt.setInt(3, score);

        pstmt.executeUpdate();
        
        System.out.println("User has been added");

        pstmt.close();
    }

    public void display() throws Exception{
        Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        
        Statement statement = conn.createStatement();

        ResultSet RS = statement.executeQuery("select * from users");

        while(RS.next()){
            System.out.println(RS.getString("userID")+".  "+RS.getString("username"));
        }
       

        statement.close();
    }

    public void finduser(int choice) throws Exception{
        Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
        
        PreparedStatement pstmt = conn.prepareStatement("select * from users where userID = ?");
        pstmt.setInt(1, choice);
        ResultSet RS = pstmt.executeQuery();

        
        while (RS.next()) {
            name = RS.getString("username");
            score = RS.getInt("score");
        }

        pstmt.close();
    }

    public void updatescore(int id, int chances) throws Exception{
        Connection conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);

        Statement stmt = conn.createStatement();

        String query = "update users set score = score + " + chances + " where userid = " + id + ";" ;

        stmt.executeUpdate(query);
    }

}
