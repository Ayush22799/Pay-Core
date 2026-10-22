package com.paycore.transaction;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TransactionResultTest {

    @Test
    public void validateSuccessfulTransactionResult(){
        Transaction transaction = new Transaction(101, 201, 5000, TransactionType.WITHDRAWAL);
        transaction.markSuccessful();
        TransactionResult result = TransactionResult.success(transaction);
        Assertions.assertEquals(TransactionStatus.SUCCESSFUL, transaction.getStatus());
        Assertions.assertNull(result.getFailureReason());
        Assertions.assertTrue(result.isSuccess());
    }

    @Test
    public void validateFailedTransactionResult(){
        Transaction transaction = new Transaction(101, 201, 5000, TransactionType.WITHDRAWAL);
        transaction.markFailed();
        TransactionResult result = TransactionResult.failure(transaction, TransactionFailureReason.INSUFFICIENT_FUNDS);
        Assertions.assertEquals(TransactionStatus.FAILED, transaction.getStatus());
        Assertions.assertEquals(TransactionFailureReason.INSUFFICIENT_FUNDS, result.getFailureReason());
        Assertions.assertFalse(result.isSuccess());
    }
}
