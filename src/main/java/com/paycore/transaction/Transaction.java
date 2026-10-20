package com.paycore.transaction;

public class Transaction {
    private final long transactionId;
    private final long accountId;
    private final long amountInMinorUnits;
    private final TransactionType type;
    private TransactionStatus status;

   public Transaction(long transactionId, long accountId, long amountInMinorUnits, TransactionType type){
        if(transactionId <= 0 || accountId <= 0 || amountInMinorUnits <= 0 || type == null) throw new IllegalArgumentException("Provided value is invalid");
        this.transactionId = transactionId;
        this.accountId = accountId;
        this.amountInMinorUnits = amountInMinorUnits;
        this.type = type;
        this.status = TransactionStatus.PENDING;
    }

    public long getTransactionId(){
       return transactionId;
    }

    public long getAccountId(){
       return accountId;
    }

    public long getAmountInMinorUnits(){
       return amountInMinorUnits;
    }

    public TransactionType getTransactionType(){
       return type;
    }

    public void markSuccessful(){
       if(status != TransactionStatus.PENDING) throw new IllegalStateException("Transaction is in invalid status");
       status = TransactionStatus.SUCCESSFUL;
    }

    public void markFailed(){
        if(status != TransactionStatus.PENDING) throw new IllegalStateException("Transaction is in invalid status");
        status = TransactionStatus.FAILED;
    }

    public TransactionStatus getStatus(){
       return status;
    }
}
