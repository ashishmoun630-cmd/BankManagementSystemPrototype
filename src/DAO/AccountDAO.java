package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import Utils.InputHandler;
import Utils.messagePrinter ;
import Utils.Constants ;

public class AccountDAO {
    private Connection connection ;
    private messagePrinter messagePrinter ;
    private InputHandler inputHandler ;

    private PreparedStatement preparedStatement_For_Creating_A_New_Acc ;
    private PreparedStatement preparedStatement_For_Deleting_A_Account ;





    public AccountDAO(Connection connection ){
        this.connection = connection ;
        this.messagePrinter = new messagePrinter( Constants.AccDAO_Output_FilePath) ;
        this.inputHandler = new InputHandler( Constants.AccDAO_Input_FilePath ) ;

        try {
            this.preparedStatement_For_Creating_A_New_Acc = connection.prepareStatement(
                            "INSERT into accounts (holder_name , gender , pin_hash ) value(?,?,?) ;"
                                , PreparedStatement.RETURN_GENERATED_KEYS );

            this.preparedStatement_For_Deleting_A_Account = connection.prepareStatement(
                                "DELETE form accounts WHERE account_number = ? ;");
        }
        catch (SQLException e) {e.printStackTrace(); }
    }



    public long createAccount() {

        this.messagePrinter.writeMessage("Enter your name : ");
        String holder_name = this.inputHandler.nextString();
        this.messagePrinter.writeMessage(holder_name );

        this.messagePrinter.writeMessage("Enter your gender (Male , Female , Others ) : ");
        String gender = this.inputHandler.nextString();
        this.messagePrinter.writeMessage(gender);

        this.messagePrinter.writeMessage("Enter your pinCode : ");
        String pinHash = this.inputHandler.nextString();
        this.messagePrinter.writeMessage(pinHash) ;

        try {
            this.preparedStatement_For_Creating_A_New_Acc.setString(1, holder_name);
            this.preparedStatement_For_Creating_A_New_Acc.setString(2, gender);
            this.preparedStatement_For_Creating_A_New_Acc.setString(3, pinHash);

            int rowsAffected = this.preparedStatement_For_Creating_A_New_Acc.executeUpdate() ;
            ResultSet resultSet = this.preparedStatement_For_Creating_A_New_Acc.getGeneratedKeys() ;
            this.messagePrinter.writeMessage("Number of rows affects : "+ rowsAffected) ;
            if(resultSet.next() ) {
                this.messagePrinter.writeMessage("Your Account Number is : " + resultSet.getLong(1));
            }else {
                this.connection.rollback();
                return -1 ;
            }

            this.connection.commit();


            return resultSet.getLong(1) ;
        }
        catch (SQLException e ) {
            e.printStackTrace();
            try {
                this.connection.rollback();
            }catch (SQLException e2 ) {e.printStackTrace();}
        }
        return -1 ;

    }

}
