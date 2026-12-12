package DAO;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


import Models.Account;
import Utils.Constants ;

public class AccountDAO {
    private final Connection connection ;


    public AccountDAO(Connection connection ){
        this.connection = connection ;
    }

    public Account getAccountByNumber(long account_Number ){

        String retrieveAccount_Query = "select * from accounts WHERE account_number = ? ;";
        try(PreparedStatement RetrieveAccount_Statement =
                    this.connection.prepareStatement(retrieveAccount_Query) ) {
            RetrieveAccount_Statement.setLong(Constants.AccountTable.ColumnIndex.Account_Number , account_Number ) ;

            try( ResultSet resultSet = RetrieveAccount_Statement.executeQuery() ) {
                if( resultSet.next() ) return new Account(resultSet);
                return null ;
            }
        }
        catch (SQLException e ) {
            return null ;
        }
    }


    public long createAccount(Account account ) {

        String createAccount_Query = "INSERT into accounts (holder_name , gender , pin_hash ) value(?,?,?) ;";
        try (PreparedStatement createAccount_Statement = this.connection.prepareStatement(
                createAccount_Query , PreparedStatement.RETURN_GENERATED_KEYS
        ) ){

            createAccount_Statement.setString( 1 , account.getHolderName() );
            createAccount_Statement.setString(2 , account.getHolderGender() );
            createAccount_Statement.setString(3 , account.getPinHash() ) ;

            int numberOfRowsAffected = createAccount_Statement.executeUpdate() ;
            if( numberOfRowsAffected == 0 ) return -1 ;
            try ( ResultSet resultSet = createAccount_Statement.getGeneratedKeys() ){
                resultSet.next() ;
                long accountNumber = resultSet.getLong(1) ;
                this.connection.commit() ;
                return accountNumber ;
            }

        }
        catch (SQLException e ) {
            try {
                this.connection.rollback();
            }catch (SQLException e2 ) { e.printStackTrace(); }
            return -1 ;
        }

    }
    public boolean deleteAccount( long account_number ) {

        String deleteAccount_Query = "Delete from accounts WHERE account_number = ? ;" ;
        try (PreparedStatement deletionStatement =
                      this.connection.prepareStatement(deleteAccount_Query) ){
            deletionStatement.setLong(Constants.AccountTable.ColumnIndex.Account_Number , account_number ) ;

            int number_Of_Rows_Affected = deletionStatement.executeUpdate() ;
            this.connection.commit() ;
            return number_Of_Rows_Affected > 0 ;
        }
        catch (SQLException e) {
            try {
                this.connection.rollback() ;
            }
            catch (SQLException e2 ) {
                e2.printStackTrace() ;
            }
            return false ;
        }


    }

    public List<Account> getAllAccounts() throws SQLException {
        String getAllAcc_Query = "Select * FROM accounts ;" ;
        PreparedStatement getAllAcc_Statement = this.connection.prepareStatement(getAllAcc_Query);
        ResultSet resultSet = getAllAcc_Statement.executeQuery();

        List<Account> listOfAllAccounts = new ArrayList<>();
        while (resultSet.next()) {
            listOfAllAccounts.add(new Account(resultSet)) ;
        }
        return listOfAllAccounts ;

    }

    public boolean UpdateAccountName( long account_number , String new_Name ) throws SQLException {
        String updateQuery = "UPDATE accounts set holder_name = ? WHERE account_number = ? ;" ;

        try ( PreparedStatement updateStatement = this.connection.prepareStatement(updateQuery)) {
            updateStatement.setString(1, new_Name);
            updateStatement.setLong(2, account_number);
            int numberOFRowsAffected = updateStatement.executeUpdate();
            if (numberOFRowsAffected == 1) this.connection.commit();
            else this.connection.rollback();

            return numberOFRowsAffected == 1 ;
        }
    }
    public boolean UpdateAccountGender( long account_number , String updatedGender ) throws SQLException {
        String updateQuery = "UPDATE accounts set gender = ? WHERE account_number = ? ;" ;

        try( PreparedStatement updateStatement = this.connection.prepareStatement(updateQuery) ) {
            updateStatement.setString(1, updatedGender);
            updateStatement.setLong(2, account_number);
            int numberOFRowsAffected = updateStatement.executeUpdate();
            if (numberOFRowsAffected == 1) this.connection.commit();
            else this.connection.rollback();

            return numberOFRowsAffected == 1;
        }
    }
    public boolean UpdateAccountPinHash( long account_number , String new_PinHash ) throws SQLException {
        String updateQuery = "UPDATE accounts set pin_hash = ? WHERE account_number = ? ;" ;

        try ( PreparedStatement updateStatement = this.connection.prepareStatement(updateQuery) ) {
            updateStatement.setString(1, new_PinHash);
            updateStatement.setLong(2, account_number);

            int numberOFRowsAffected = updateStatement.executeUpdate();
            if (numberOFRowsAffected == 1) this.connection.commit();
            else this.connection.rollback();

            return numberOFRowsAffected == 1;
        }
    }

    public boolean accountExists(long account_number ) throws SQLException {
        String existCheckQuery = "SELECT 1 from accounts WHERE account_number = ? ; " ;
        PreparedStatement existence_Statement = this.connection.prepareStatement(existCheckQuery) ;
        existence_Statement.setLong(1 , account_number );
        ResultSet resultSet = existence_Statement.executeQuery() ;

        boolean account_exists = resultSet.next() ;
        return account_exists ;

    }

    public boolean updateBalance(BigDecimal change_balance_By , long account_number ) throws SQLException {
        String updateBalanceQuery = "UPDATE accounts SET balance = balance + ? WHERE account_number = ? ; " ;
        PreparedStatement updateBalanceStatement = this.connection.prepareStatement(updateBalanceQuery) ;
        updateBalanceStatement.setLong(2 , account_number );
        updateBalanceStatement.setBigDecimal(1 , change_balance_By );

        int number_of_rows_affected = updateBalanceStatement.executeUpdate() ;
        if(number_of_rows_affected == 1 ) this.connection.commit() ;
        else this.connection.rollback() ;
        return number_of_rows_affected == 1 ;
    }

}
