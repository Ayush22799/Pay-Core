package com.paycore.account.transaction;

import com.paycore.account.BankAccount;
import com.paycore.transaction.Transaction;
import com.paycore.transaction.TransactionService;
import com.paycore.transaction.TransactionStatus;
import com.paycore.transaction.TransactionType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TransactionServiceTest {

    @Test
    public void validateSuccessfulWithdrawal(){
        BankAccount account = new BankAccount(101, 5000);
        Transaction transaction = TransactionService.processWithdrawal(account, 1, 1500);
        Assertions.assertEquals(TransactionStatus.SUCCESSFUL, transaction.getStatus());
        Assertions.assertEquals(3500, account.getBalanceInMinorUnits());
        Assertions.assertEquals(TransactionType.WITHDRAWAL, transaction.getTransactionType());
    }

    @Test
    public void validateInsufficientFundsWithdrawal(){
        BankAccount account = new BankAccount(101, 1000);
        Assertions.assertThrows(IllegalArgumentException.class, () -> TransactionService.processWithdrawal(account, 1, 1500));
        Assertions.assertEquals(1000, account.getBalanceInMinorUnits());
    }

    @Test
    public void validateNullAccount(){
        Assertions.assertThrows(IllegalArgumentException.class, () -> TransactionService.processWithdrawal(null, 1, 1500));
    }

    @Test
    public void validateFullBalanceSuccessfulWithdrawal(){
        BankAccount account = new BankAccount(101, 5000);
        Transaction transaction = TransactionService.processWithdrawal(account, 1, 5000);
        Assertions.assertEquals(TransactionStatus.SUCCESSFUL, transaction.getStatus());
        Assertions.assertEquals(0, account.getBalanceInMinorUnits());
        Assertions.assertEquals(TransactionType.WITHDRAWAL, transaction.getTransactionType());
    }

}
