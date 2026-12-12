package Services;
import DAO.AccountDAO;
import DataBase.DBConnection;
import Models.Account;
import Models.Pair;
import Utils.Constants;
import Utils.InputHandler;
import Utils.MessagePrinter;
import Utils.PinHasherAndAuthenticator;

import java.math.BigDecimal;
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
            else if (input == 4 ) {
                this.UpdateAccount() ;
            }
            else if(input == 5 ){
                this.accountExists() ;
            }

            else if(input == 6 ) {
                this.balanceRelated() ;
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
        String message = "\n#################################\n" ;
        message += "Enter 1 to Create an account\n" ;
        message += "Enter 2 to Check an account\n" ;
        message += "Enter 3 to delete an account\n" ;
        message += "Enter 4 to update an account\n" ;
        message += "Enter 5 to check existence of an account\n" ;
        message += "Enter 6 for balance related stuff !\n" ;


        message += "Enter -1 to Leave !" ;
        message += "\n#################################\n" ;
        this.messagePrinter.writeMessage(message) ;

    }
    private void showUpdateAccountOptions(){
        String message = "\n#################################\n" ;
        message += "Enter 1 to Update holder's name !\n" ;
        message += "Enter 2 to Update holder's gender !\n" ;
        message += "Enter 3 to Update pin Code \n" ;

        message += "Enter -1 to Leave !" ;
        message += "\n#################################\n" ;
    }
    private void showBalanceRelatedOptions(){
        String message = "\n####################\n" ;
        message += "Enter 1 to check balance .\n" ;
        message += "Enter 2 to deposit some amount .\n" ;
        message += "Enter 3 to withdraw some amount .\n" ;
        message += "\n####################\n" ;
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
        Pair<Account , Long> pair = this.accountNumberAndPinAuthentication() ;
        if(pair == null ) return ;
        Account account = pair.getObject1() ;

        this.messagePrinter.writeMessage("Account holder is : "
                + account.getHolderName() + " ( " + account.getHolderGender() + " )" );
        this.messagePrinter.writeMessage("Current Balance is : ₹ " + account.getBalance() );

    }
    private boolean pinCodeAuthentication(Account account ) {
        this.messagePrinter.writeMessage("Enter your security pin Code : ");
        String pinCode = this.inputHandler.nextString() ;
        boolean isCorrect_PinCode = PinHasherAndAuthenticator.authenticate(pinCode , account.getPinHash() ) ;
        return isCorrect_PinCode ;
    }
    private long askForAccountNumber(){
        this.messagePrinter.writeMessage("Enter the account number : ");
        long accountNumber = this.inputHandler.nextLong() ;
        return accountNumber ;
    }
    private Pair<Account , Long > accountNumberAndPinAuthentication(){
        long accountNumber = this.askForAccountNumber() ;
        Account account = accountDAO.getAccountByNumber(accountNumber ) ;

        if(account == null ) {
            this.messagePrinter.writeMessage("This account does not exists !");
            return null ;
        }

        if ( pinCodeAuthentication( account ) ) return new Pair<>(account , accountNumber ) ;
        this.messagePrinter.writeMessage("Incorrect pin Code !") ;
        return null ;
    }

    private void deleteAccount(){
        Pair<Account , Long> pair = this.accountNumberAndPinAuthentication() ;
        if(pair == null ) return ;
        long accountNumber = pair.getObject2() ;

        boolean isDeleted = accountDAO.deleteAccount(accountNumber) ;
        if( isDeleted ) this.messagePrinter.writeMessage("Account Deleted properly !");
        else {
            this.messagePrinter.writeMessage("Could not delete this account !");
        }

    }

    private void UpdateAccount(){
        Pair<Account , Long> pair = this.accountNumberAndPinAuthentication() ;
        if(pair == null ) return ;
        this.showUpdateAccountOptions() ;
        long input = this.inputHandler.nextLong() ;

        boolean updated = false ;
        long account_number = pair.getObject2() ;

        if(input == 1 ) {
            this.messagePrinter.writeMessage("Enter your new name : ");
            String name = this.inputHandler.nextString() ;
            try {
                updated = this.accountDAO.UpdateAccountName(account_number, name);
            }
            catch (SQLException e) {
                this.messagePrinter.writeMessage("Could not Update account Credentials properly !") ;
            }
        }
        else if (input == 2 ) {
            this.messagePrinter.writeMessage("Enter your correct Gender (Male , Female , Others ) : ");
            String gender = this.inputHandler.nextString() ;
            try {
                updated = this.accountDAO.UpdateAccountGender(account_number , gender ) ;
            }
            catch (SQLException e){
                this.messagePrinter.writeMessage("Could not Update account Credentials properly !") ;
            }
        }
        else if (input == 3 ) {
            this.messagePrinter.writeMessage("Enter your new pin Code : ");
            String pinCode = this.inputHandler.nextString() ;
            String pinHash = PinHasherAndAuthenticator.pinHash(pinCode) ;
            try {
                updated = this.accountDAO.UpdateAccountPinHash(account_number , pinHash ) ;
            }
            catch (SQLException e ){
                this.messagePrinter.writeMessage("Could not Update account Credentials properly !");
            }
        }
        else if(input == -1 ) {
            return ;
        }
        else {
            this.messagePrinter.writeMessage("Invalid Option !");
        }

        if(updated ) this.messagePrinter.writeMessage("Updated successfully !");
        else this.messagePrinter.writeMessage("Could Not Update") ;

    }
    private void accountExists(){
        long account_number = this.askForAccountNumber() ;
        try {
            boolean account_exists = this.accountDAO.accountExists(account_number);
            if (account_exists) this.messagePrinter.writeMessage("This account exists !");
            else this.messagePrinter.writeMessage("It does not exists !");
        }
        catch (SQLException e) {
            this.messagePrinter.writeMessage("SQL connection failed !");
        }

    }

    private void balanceRelated(){
        this.showBalanceRelatedOptions() ;
        long input = this.inputHandler.nextLong() ;
        if(input == -1 ) return ;
        if(input > 3 ) {
            this.messagePrinter.writeMessage("Invalid option !");
            return ;
        }

        Pair<Account , Long> pair = this.accountNumberAndPinAuthentication() ;
        if(pair == null ) return ;

        if(input == 1 ) {
            checkBalance(pair) ;
            return ;
        }


        this.messagePrinter.writeMessage("Enter the amount : ");
        BigDecimal amount = new BigDecimal( inputHandler.nextDouble() ) ;
        if( amount.floatValue() < 0 ) {
            this.messagePrinter.writeMessage("Invalid amount !");
            return ;
        }

        if(input == 2 ) deposit(amount , pair ) ;
        else withdraw(amount , pair ) ;
    }

    private void checkBalance(Pair<Account , Long > pair ){
        BigDecimal balance = pair.getObject1().getBalance() ;
        this.messagePrinter.writeMessage("Your current balance is : ₹ " + balance.floatValue() ) ;
    }

    private void deposit(BigDecimal amount , Pair<Account , Long > pair ){
        try {
            boolean transactionWentThrough =  this.accountDAO.updateBalance(amount, pair.getObject2()) ;
            if( transactionWentThrough ) {
                this.messagePrinter.writeMessage("Money deposited successfully !");
            }
            else {
                this.messagePrinter.writeMessage("Transaction failed !") ;
            }
        }
        catch (SQLException e){
            this.messagePrinter.writeMessage("SQL connection failed !");
        }
    }
    private void withdraw(BigDecimal amount , Pair<Account , Long> pair ){
        try {
            boolean transactionWentThrough =  this.accountDAO.updateBalance( amount.negate() , pair.getObject2()) ;
            if( transactionWentThrough ) {
                this.messagePrinter.writeMessage("Money withdraw successful !");
            }
            else {
                this.messagePrinter.writeMessage("Transaction failed !") ;
            }
        }
        catch (SQLException e){
            this.messagePrinter.writeMessage("SQL connection failed !");
        }
    }


}
