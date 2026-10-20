package com.paycore.account.transaction;

import com.paycore.transaction.Transaction;
import com.paycore.transaction.TransactionStatus;
import com.paycore.transaction.TransactionType;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TransactionTest {

    @Test
    public void validateSuccessfulTransactionCreationOfTypeDeposit(){
        Transaction transaction = new Transaction(101, 201, 500, TransactionType.DEPOSIT);
        Assertions.assertEquals(101, transaction.getTransactionId());
        Assertions.assertEquals(201, transaction.getAccountId());
        Assertions.assertEquals(500, transaction.getAmountInMinorUnits());
        Assertions.assertEquals(TransactionType.DEPOSIT, transaction.getTransactionType());
        Assertions.assertEquals(TransactionStatus.PENDING, transaction.getStatus());
    }

    @Test
    public void validateInvalidTransactionId(){
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Transaction(0, 201, 500, TransactionType.DEPOSIT));
    }

    @Test
    public void validateInvalidAccountId(){
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Transaction(101, 0, 500, TransactionType.DEPOSIT));
    }

    @Test
    public void validateInvalidTransactionAmount(){
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Transaction(101, 201, 0, TransactionType.DEPOSIT));
    }

    @Test
    public void validateNullTransactionType(){
        Assertions.assertThrows(IllegalArgumentException.class, () -> new Transaction(101, 201, 500, null));
    }

    @Test
    public void validateMarkSuccessful(){
        Transaction transaction = new Transaction(101, 201, 500, TransactionType.DEPOSIT);
        transaction.markSuccessful();
        Assertions.assertEquals(101, transaction.getTransactionId());
        Assertions.assertEquals(201, transaction.getAccountId());
        Assertions.assertEquals(500, transaction.getAmountInMinorUnits());
        Assertions.assertEquals(TransactionType.DEPOSIT, transaction.getTransactionType());
        Assertions.assertEquals(TransactionStatus.SUCCESSFUL, transaction.getStatus());
    }

    @Test
    public void validateInvalidStateTransition(){
        Transaction transaction = new Transaction(101, 201, 500, TransactionType.DEPOSIT);
        transaction.markSuccessful();
        Assertions.assertThrows(IllegalStateException.class, transaction::markFailed);
        Assertions.assertEquals(TransactionStatus.SUCCESSFUL, transaction.getStatus());
    }

    @Test
    public void validateMarkFailed(){
        Transaction transaction = new Transaction(101, 201, 500, TransactionType.DEPOSIT);
        transaction.markFailed();
        Assertions.assertEquals(TransactionStatus.FAILED, transaction.getStatus());
        Assertions.assertThrows(IllegalStateException.class, transaction::markSuccessful);
        Assertions.assertEquals(TransactionStatus.FAILED, transaction.getStatus());
    }
}
