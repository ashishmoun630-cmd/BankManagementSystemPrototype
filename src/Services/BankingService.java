package Services;
import DataBase.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;

public class BankingService {
    private Connection connection ;
    public BankingService(){
        try {

            this.connection = DBConnection.getConnection();
            this.connection.setAutoCommit(false);



        }
        catch (SQLException e ) {e.printStackTrace() ;}

    }
}
