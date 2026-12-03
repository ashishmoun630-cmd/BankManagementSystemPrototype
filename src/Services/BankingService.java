package Services;
import DataBase.DBConnection;

import java.sql.Connection;

public class BankingService {
    private Connection connection ;
    public BankingService(){
        this.connection = DBConnection.getConnection() ;

    }
}
