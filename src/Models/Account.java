package Models;

import Utils.Constants;

import java.math.BigDecimal;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Account {
    private long accountNumber ;
    private String holderName ;
    private String holderGender ;
    private String pinHash ;
    private BigDecimal balance ;
    public Account(){}
    public Account(ResultSet resultSet ) throws SQLException {
        this.accountNumber = resultSet.getLong(Constants.AccountTable.ColumnIndex.Account_Number ) ;
        this.holderName = resultSet.getString(Constants.AccountTable.ColumnIndex.Holder_s_Name ) ;
        this.holderGender = resultSet.getString(Constants.AccountTable.ColumnIndex.Gender ) ;
        this.pinHash = resultSet.getString(Constants.AccountTable.ColumnIndex.Pin_Hash ) ;
        this.balance = resultSet.getBigDecimal(Constants.AccountTable.ColumnIndex.balance ) ;
    }

    public long getAccountNumber() {
        return accountNumber;
    }
    public String getHolderName() {
        return holderName;
    }
    public String getHolderGender() {
        return holderGender;
    }
    public String getPinHash() {
        return pinHash;
    }
    public BigDecimal getBalance() {
        return balance;
    }
    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }
    public void setHolderGender(String holderGender) {
        this.holderGender = holderGender;
    }
    public void setPinHash(String pinHash){
        this.pinHash = pinHash ;
    }

}
