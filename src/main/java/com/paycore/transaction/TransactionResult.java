package com.paycore.transaction;

public class TransactionResult {
    private final Transaction transaction;
    private final TransactionFailureReason failureReason;

    private TransactionResult(Transaction transaction, TransactionFailureReason failureReason){
        if(transaction == null) throw new IllegalArgumentException("Transaction should no be null");
        this.transaction = transaction;
        this.failureReason = failureReason;
    }

    public static TransactionResult success(Transaction transaction){
        if(transaction == null) throw new IllegalArgumentException("Transaction should not be null");
        if(transaction.getStatus() == TransactionStatus.FAILED || transaction.getStatus() == TransactionStatus.PENDING) throw new IllegalArgumentException("Transaction should be in successful state");
        return new TransactionResult(transaction, null);
    }

    public static TransactionResult failure(Transaction transaction, TransactionFailureReason transactionFailureReason){
        if(transaction == null) throw new IllegalArgumentException("Transaction should not be null");
        if(transaction.getStatus() == TransactionStatus.SUCCESSFUL || transaction.getStatus() == TransactionStatus.PENDING) throw new IllegalArgumentException("Transaction should be in failed state");
        if(transactionFailureReason == null) throw new IllegalArgumentException("Failure reasons should not be null in case of failed transaction");
        return new TransactionResult(transaction, transactionFailureReason);
    }

    public Transaction getTransaction(){
        return transaction;
    }

    public TransactionFailureReason getFailureReason() {
        return failureReason;
    }

    public boolean isSuccess(){
        return failureReason==null;
    }
}
