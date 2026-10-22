package com.paycore.transaction;

import com.paycore.account.BankAccount;
import com.paycore.exception.InsufficientFundsException;

public class TransactionService {

    public static TransactionResult processWithdrawal(BankAccount account, long transactionId, long amountInMinorUnits) {
        if (account == null) {
            throw new IllegalArgumentException("Bank account cannot be null");
        }

        Transaction transaction = new Transaction(transactionId, account.getAccountId(), amountInMinorUnits, TransactionType.WITHDRAWAL);
        try {
            account.withdraw(amountInMinorUnits);
        }
        catch (InsufficientFundsException e){
            transaction.markFailed();
            return TransactionResult.failure(transaction, TransactionFailureReason.INSUFFICIENT_FUNDS);
        }
        transaction.markSuccessful();
        return TransactionResult.success(transaction);
    }
}
