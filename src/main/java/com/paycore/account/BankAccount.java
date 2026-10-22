package com.paycore.account;

import com.paycore.exception.InsufficientFundsException;

public class BankAccount {

    private final long accountId;
    private long balanceInMinorUnits;

    public BankAccount(long accountId, long openingBalanceInMinorUnits){
        if (accountId <=0) throw new IllegalArgumentException("Account number cannot be lesser than or equal to zero");
        if (openingBalanceInMinorUnits < 0) throw new IllegalArgumentException("Opening balance cannot be negative");
        this.accountId=accountId;
        this.balanceInMinorUnits=openingBalanceInMinorUnits;
    }

    public void deposit(long amountInMinorUnits){
        if(amountInMinorUnits<=0) throw new IllegalArgumentException("Deposit amount must be positive");
        balanceInMinorUnits = Math.addExact(amountInMinorUnits, balanceInMinorUnits);
    }

    public void withdraw(long amountInMinorUnits) throws InsufficientFundsException {
        if(amountInMinorUnits <= 0) throw new IllegalArgumentException("Withdrawal amount must be positive");
        if(amountInMinorUnits > this.balanceInMinorUnits) throw new InsufficientFundsException("Insufficient Balance");
        balanceInMinorUnits -= amountInMinorUnits;
    }

    public long getAccountId(){
        return accountId;
    }

    public long getBalanceInMinorUnits(){
        return balanceInMinorUnits;
    }
}
