package Models;

import java.math.BigDecimal;

public class Account {
    private long accountNumber ;
    private String holderName ;
    private String holderGender ;
    private String pinHash ;
    public BigDecimal balance ;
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

}
