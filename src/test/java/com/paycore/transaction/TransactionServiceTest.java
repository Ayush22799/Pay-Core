package com.paycore.transaction;

import com.paycore.account.BankAccount;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TransactionServiceTest {

    @Test
    public void validateSuccessfulWithdrawal(){
        BankAccount account = new BankAccount(101, 5000);
        TransactionResult result = TransactionService.processWithdrawal(account, 1, 1500);
        Assertions.assertEquals(TransactionStatus.SUCCESSFUL, result.getTransaction().getStatus());
        Assertions.assertEquals(3500, account.getBalanceInMinorUnits());
        Assertions.assertEquals(TransactionType.WITHDRAWAL, result.getTransaction().getTransactionType());
        Assertions.assertTrue(result.isSuccess());
    }

    @Test
    public void validateInsufficientFundsWithdrawal(){
        BankAccount account = new BankAccount(101, 1000);
        TransactionResult result = TransactionService.processWithdrawal(account, 1, 1500);
        Assertions.assertFalse(result.isSuccess());
        Assertions.assertEquals(TransactionFailureReason.INSUFFICIENT_FUNDS, result.getFailureReason());
        Assertions.assertEquals(1000, account.getBalanceInMinorUnits());
        Assertions.assertEquals(TransactionStatus.FAILED, result.getTransaction().getStatus());
    }

    @Test
    public void validateNullAccount(){
        Assertions.assertThrows(IllegalArgumentException.class, () -> TransactionService.processWithdrawal(null, 1, 1500));
    }

    @Test
    public void validateFullBalanceSuccessfulWithdrawal(){
        BankAccount account = new BankAccount(101, 5000);
        TransactionResult result = TransactionService.processWithdrawal(account, 1, 5000);
        Assertions.assertEquals(TransactionStatus.SUCCESSFUL, result.getTransaction().getStatus());
        Assertions.assertEquals(0, account.getBalanceInMinorUnits());
        Assertions.assertEquals(TransactionType.WITHDRAWAL, result.getTransaction().getTransactionType());
        Assertions.assertTrue(result.isSuccess());
    }

    @Test
    public void validateZeroAmountWithdrawal(){
        BankAccount account = new BankAccount(101, 5000);
        Assertions.assertThrows(IllegalArgumentException.class, ()-> TransactionService.processWithdrawal(account, 1, 0));
        Assertions.assertEquals(5000, account.getBalanceInMinorUnits());
    }
}
