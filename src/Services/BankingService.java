package Services;
import DAO.AccountDAO;
import DataBase.DBConnection;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class BankingService {
    private Connection connection ;
    private AccountDAO accountDAO ;




    public BankingService(){

        try {
            this.connection = DBConnection.getConnection();
            this.connection.setAutoCommit(false);
        }
        catch (SQLException e ) {e.printStackTrace() ;}
        this.accountDAO = new AccountDAO( this.connection  ) ;


    }

    public void start(){
        this.accountDAO.createAccount() ;
    }



}
