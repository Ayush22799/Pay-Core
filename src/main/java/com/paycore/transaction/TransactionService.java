package com.paycore.transaction;

import com.paycore.account.BankAccount;

public class TransactionService {

    public static Transaction processWithdrawal(BankAccount account, long transactionId, long amountInMinorUnits) {
        if (account == null) {
            throw new IllegalArgumentException("Bank account cannot be null");
        }

        Transaction transaction = new Transaction(transactionId, account.getAccountId(), amountInMinorUnits, TransactionType.WITHDRAWAL);
        try {
            account.withdraw(amountInMinorUnits);
            transaction.markSuccessful();
        }
        catch (IllegalArgumentException iae){
            transaction.markFailed();
            throw iae;
        }
        return transaction;
    }
}
