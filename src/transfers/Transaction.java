package transfers;

import accounts.BankAccount;
import java.time.LocalDateTime;

// Premyslim, jestli pouzit record, nebo class..

public class Transaction {
  private final String uuid;
  private final LocalDateTime timestamp;
  private final BankAccount fromAccount;
  private final BankAccount toAccount;
  private final double amount;
  private final TransactionType type;

  public Transaction(String uuid, LocalDateTime timestamp,
                     BankAccount fromAccount, BankAccount toAccount,
                     double amount) {
    this(uuid, timestamp, fromAccount, toAccount, amount, TransactionType.TRANSFER);
  }

  public Transaction(String uuid, LocalDateTime timestamp,
                     BankAccount fromAccount, BankAccount toAccount,
                     double amount, TransactionType type) {
    this.uuid = uuid;
    this.timestamp = timestamp;
    this.fromAccount = fromAccount;
    this.toAccount = toAccount;
    this.amount = amount;
    this.type = type;
  }

  public String getUuid() { return this.uuid; }

  public LocalDateTime getTimestamp() { return this.timestamp; }

  public BankAccount getFromAccount() { return this.fromAccount; }

  public BankAccount getToAccount() { return this.toAccount; }

  public double getAmount() { return this.amount; }

  public TransactionType getType() { return this.type; }

  @Override
  public String toString() {
    String from = (fromAccount != null) ? fromAccount.getAccountNumber() : "EXTERNAL";
    String to = (toAccount != null) ? toAccount.getAccountNumber() : "EXTERNAL";
    return String.format("Transaction[%s | %s | %s -> %s | %.2f | %s]",
        uuid, type, from, to, amount, timestamp);
  }
}
