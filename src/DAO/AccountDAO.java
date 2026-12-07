package DAO;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


import Utils.InputHandler;
import Utils.pinHasherAndAuthenticator ;
import Utils.messagePrinter ;
import Utils.Constants ;

public class AccountDAO {
    private Connection connection ;
    private messagePrinter messagePrinter ;
    private InputHandler inputHandler ;

    private PreparedStatement preparedStatement_For_Creating_A_New_Acc ;
    private PreparedStatement preparedStatement_For_Deleting_A_Account ;
    private PreparedStatement preparedStatement_For_Retrieving_Account ;





    public AccountDAO(Connection connection ){
        this.connection = connection ;
        this.messagePrinter = new messagePrinter( Constants.AccDAO_Output_FilePath) ;
        this.inputHandler = new InputHandler( Constants.AccDAO_Input_FilePath ) ;

        try {
            this.preparedStatement_For_Creating_A_New_Acc = connection.prepareStatement(
                            "INSERT into accounts (holder_name , gender , pin_hash ) value(?,?,?) ;"
                                , PreparedStatement.RETURN_GENERATED_KEYS );

            this.preparedStatement_For_Deleting_A_Account = connection.prepareStatement(
                                "DELETE from accounts WHERE account_number = ? ;");
            this.preparedStatement_For_Retrieving_Account = connection.prepareStatement(
                                    "Select * from accounts where account_number = ? ;");

        }
        catch (SQLException e) {e.printStackTrace(); }
    }

    public void getAccountByNumber() {
        this.messagePrinter.writeMessage("Enter account number whose data you want to check : ") ;
        long account_Number = this.inputHandler.nextLong() ;
        ResultSet resultSet = getAccountByNumber(account_Number ) ;

        boolean accountRetrieved = false ;
        try {
            if(resultSet != null && resultSet.next() ) accountRetrieved = true ;
        }
        catch (SQLException e ) { e.printStackTrace() ; }

        if( accountRetrieved ) {
            this.messagePrinter.writeMessage("This account doesn't exist !");
            return ;
        }
        try {

            String name = resultSet.getString( Constants.AccountTable.ColumnIndex.Holder_s_Name );
            String gender = resultSet.getString( Constants.AccountTable.ColumnIndex.Gender ) ;
            BigDecimal balance = resultSet.getBigDecimal(Constants.AccountTable.ColumnIndex.balance ) ;
            this.messagePrinter.writeMessage("Account holder 's name is : " + name );
            this.messagePrinter.writeMessage("Their gender is : " + gender );
            this.messagePrinter.writeMessage("Current Balance : ₹ " + balance );
        }
        catch (SQLException e ) {
            e.printStackTrace() ;
        }
    }
    private ResultSet getAccountByNumber(long account_Number ){
        try {
            this.preparedStatement_For_Retrieving_Account.setLong(1 , account_Number );
            return this.preparedStatement_For_Retrieving_Account.executeQuery();
        }
        catch (SQLException e ){
            this.messagePrinter.writeMessage("This account doesn't exits !");
            e.printStackTrace() ;
            return null ;
        }
    }



    public long createAccount() {

        this.messagePrinter.writeMessage("Enter your name : ");
        String holder_name = this.inputHandler.nextString();
        this.messagePrinter.writeMessage(holder_name );

        this.messagePrinter.writeMessage("Enter your gender (Male , Female , Others ) : ");
        String gender = this.inputHandler.nextString();
        this.messagePrinter.writeMessage(gender);

        this.messagePrinter.writeMessage("Enter your pinCode : ");
        String pin = this.inputHandler.nextString() ;
        String pinHash = pinHasherAndAuthenticator.pinHash( pin ) ;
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
            this.messagePrinter.writeMessage("Wrong Creditentials !");
            e.printStackTrace();
            try {
                this.connection.rollback();
            }catch (SQLException e2 ) {e.printStackTrace();}
        }
        return -1 ;

    }
    public boolean deleteAccount() {
        this.messagePrinter.writeMessage("Enter your Account number to be deleted : "); ;
        long account_s_Number_ToBeDeleted = this.inputHandler.nextLong() ;
        ResultSet resultSet = this.getAccountByNumber(account_s_Number_ToBeDeleted ) ;

        this.messagePrinter.writeMessage("Enter you security pin : ") ;
        String pin = this.inputHandler.nextString() ;

        try {
            resultSet.next() ;
            String actualPinHash = resultSet.getString(Constants.AccountTable.ColumnIndex.Pin_Hash ) ;

            if ( pinHasherAndAuthenticator.authenticate( pin , actualPinHash ) ) {
                BigDecimal balance = resultSet.getBigDecimal( Constants.AccountTable.ColumnIndex.balance ) ;

                if( balance.floatValue() != 0 ) {
                    this.messagePrinter.writeMessage("Your account still have a balance of ₹ " + balance ) ;
                    this.messagePrinter.writeMessage("So you can not delete this account unless you withdraw this balance .");
                    return false ;
                }
                this.preparedStatement_For_Deleting_A_Account.setLong(
                        Constants.AccountTable.ColumnIndex.Account_Number , account_s_Number_ToBeDeleted
                ) ;
                int rowsAffected = this.preparedStatement_For_Deleting_A_Account.executeUpdate() ;
                if( rowsAffected == 0 ) {
                    this.messagePrinter.writeMessage("Not able to delete the account !") ;
                    return false ;
                }
                this.messagePrinter.writeMessage("Account successfully deleted ! ");
                return true ;
            }
        }
        catch (SQLException e ) { e.printStackTrace(); }



        return true ;

    }

}














