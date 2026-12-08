package Services;
import DAO.AccountDAO;
import DataBase.DBConnection;
import Models.Account;
import Utils.Constants;
import Utils.InputHandler;
import Utils.MessagePrinter;
import Utils.PinHasherAndAuthenticator;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class BankingService {
    private Connection connection ;
    private AccountDAO accountDAO ;
    private Scanner scanner ;
    private InputHandler inputHandler ;
    private MessagePrinter messagePrinter ;




    public BankingService(){
        this.scanner = new Scanner(System.in) ;
        this.messagePrinter = new MessagePrinter(Constants.Output_FilePath) ;
        this.inputHandler = new InputHandler(Constants.Input_FilePath) ;

        try {
            this.connection = DBConnection.getConnection();
        }
        catch (SQLException e ){
            this.messagePrinter.writeMessage("Not able to connect to Data Base !");
            System.exit(-1) ;
        }
        catch (ClassNotFoundException e) {
            this.messagePrinter.writeMessage("Wrong Driver Manager path !") ;
            System.exit(-1) ;
        }

        this.accountDAO = new AccountDAO( this.connection ) ;


    }

    public void start(){

        while (true ) {

            this.showOptions() ;
            int input = scanner.nextInt() ;

            if(input == 1 ) {
                this.createAccount() ;
                continue ;
            }
            else if (input == 2 ) {
                this.getAccount() ;
                continue ;
            }
            else if (input == 3 ) {
                this.deleteAccount() ;
                continue ;
            }
            else if (input == -1 ) {
                System.exit(-1) ;
            }
            else {
                this.messagePrinter.writeMessage("Invalid Option !");
            }

        }

    }

    private void showOptions(){
        String message = "Enter 1 to Create an account !\n" ;
        message += "Enter 2 to Check an account\n" ;
        message += "Enter 3 to delete an account\n" ;



        message += "Enter -1 to Leave !" ;
        this.messagePrinter.writeMessage(message) ;

    }

    private void createAccount(){
        this.messagePrinter.writeMessage("Enter your name : ") ;
        String name = this.inputHandler.nextString() ;
        this.messagePrinter.writeMessage("Enter your Gender : ");
        String Gender = this.inputHandler.nextString() ;
        this.messagePrinter.writeMessage("Enter your pin Code : ");
        String pin_Code = this.inputHandler.nextString() ;

        this.messagePrinter.writeMessage(pin_Code ) ;

        Account account = new Account() ;
        account.setHolderName(name) ;
        account.setHolderGender(Gender ) ;
        account.setPinHash( PinHasherAndAuthenticator.pinHash( pin_Code )) ;
        long accountNumber = accountDAO.createAccount(account) ;
        if(accountNumber == -1 ) {
            this.messagePrinter.writeMessage("Unable to create an account , Check your credentials !");
            return ;
        }
        this.messagePrinter.writeMessage("Your account Number is : ") ;
        this.messagePrinter.writeMessage(""+accountNumber );
    }
    private void getAccount(){
        this.messagePrinter.writeMessage("Enter the account number you want to check : ");
        long accountNumber = this.inputHandler.nextLong() ;
        Account account = accountDAO.getAccountByNumber(accountNumber ) ;

        if(account == null ) {
            this.messagePrinter.writeMessage("This account does not exists !");
            return ;
        }

        if ( pinCodeAuthentication( account ) ) {
            this.messagePrinter.writeMessage("Account holder is : "
                    + account.getHolderName() + " ( " + account.getHolderGender() + " )" );
            this.messagePrinter.writeMessage("Current Balance is : ₹ " + account.getBalance() );
        }
        else {
            this.messagePrinter.writeMessage("Incorrect pin Code !");
        }

    }
    private boolean pinCodeAuthentication(Account account ) {
        this.messagePrinter.writeMessage("Enter your security pin Code : ");
        String pinCode = this.inputHandler.nextString() ;
        boolean isCorrect_PinCode = PinHasherAndAuthenticator.authenticate(pinCode , account.getPinHash() ) ;
        return isCorrect_PinCode ;
    }

    private void deleteAccount(){
        this.messagePrinter.writeMessage("Enter the account number you want to check : ");
        long accountNumber = this.inputHandler.nextLong() ;
        Account account = accountDAO.getAccountByNumber(accountNumber ) ;

        if(account == null ) {
            this.messagePrinter.writeMessage("This account does not exists !");
            return ;
        }

        if ( pinCodeAuthentication( account ) ) {
            boolean isDeleted = accountDAO.deleteAccount(accountNumber) ;
            if(isDeleted ) this.messagePrinter.writeMessage("Account Deleted properly !");
            else {
                this.messagePrinter.writeMessage("Could not delete this account !");
            }

        }
        else {
            this.messagePrinter.writeMessage("Incorrect pin Code !");
        }
    }


}
