package com.paycore.account;

import com.paycore.exception.InsufficientFundsException;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class BankAccountTest {

    @Test
    public void validateSuccessfulDeposit(){
        BankAccount account = new BankAccount(101, 5000);
        account.deposit(1000);
        Assertions.assertEquals(6000, account.getBalanceInMinorUnits());

    }

    @Test
    public void validateInsufficientBalance(){
        BankAccount account = new BankAccount(101, 1000);
        Assertions.assertThrows(InsufficientFundsException.class, () -> account.withdraw(1500));
        Assertions.assertEquals(1000, account.getBalanceInMinorUnits());
    }

    @Test
    public void validateZeroDeposit(){
        BankAccount account = new BankAccount(101, 5000);
        Assertions.assertThrows(IllegalArgumentException.class, () -> account.deposit(0));
        Assertions.assertEquals(5000, account.getBalanceInMinorUnits());
    }

    @Test
    public void validateNegativeWithdrawal(){
        BankAccount account = new BankAccount(101, 5000);
        Assertions.assertThrows(IllegalArgumentException.class, () -> account.withdraw(-2000));
        Assertions.assertEquals(5000, account.getBalanceInMinorUnits());
    }

    @Test
    public void validateNegativeOpeningBalance(){
        Assertions.assertThrows(IllegalArgumentException.class, () -> new BankAccount(101, -5000));
    }

    @Test
    public void validateInvalidAccountId(){
        Assertions.assertThrows(IllegalArgumentException.class, () -> new BankAccount(-101, 5000));
    }

    @Test
    public void validateDepositOverflow(){
        BankAccount account = new BankAccount(101, Long.MAX_VALUE);
        Assertions.assertThrows(ArithmeticException.class, () -> account.deposit(1));
        Assertions.assertEquals(Long.MAX_VALUE, account.getBalanceInMinorUnits());
    }

    @Test
    public void validateFullBalanceWithdrawal() throws InsufficientFundsException {
        BankAccount account = new BankAccount(101, 5000);

        account.withdraw(5000);

        Assertions.assertEquals(0, account.getBalanceInMinorUnits());
    }
}
