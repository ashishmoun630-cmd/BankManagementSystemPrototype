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
    private Scanner scanner ;




    public BankingService(){
        this.scanner = new Scanner(System.in) ;
        try {
            this.connection = DBConnection.getConnection();
            this.connection.setAutoCommit(false);
        }
        catch (SQLException e ) {e.printStackTrace() ;}
        this.accountDAO = new AccountDAO( this.connection  ) ;


    }

    public void start(){
        int input = 0 ;
        while (input > -1 ) {
            input = scanner.nextInt() ;

            if(input == 1 ) accountDAO.createAccount() ;
            else if (input == 2 ) accountDAO.getAccountByNumber() ;
            else if(input == 3 ) accountDAO.deleteAccount() ;
        }
    }



}
