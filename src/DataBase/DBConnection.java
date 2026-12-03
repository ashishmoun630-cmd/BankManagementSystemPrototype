package DataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String url = "jdbc:mysql://127.0.0.1:3306/bank_database" ;
    private static final String username = "root" ;
    private static final String password = "date20071993" ;
    public static Connection getConnection(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection( url , username , password ) ;
        }
        catch (ClassNotFoundException | SQLException e){
            e.printStackTrace() ;
        }

        return null ;
    }

}
