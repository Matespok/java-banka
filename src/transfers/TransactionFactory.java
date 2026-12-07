package transfers;

import accounts.BankAccount;
import java.time.LocalDateTime;
import java.util.UUID;

import com.google.inject.Inject;

public class TransactionFactory {
  public Transaction createTransaction(BankAccount fromAccount,
      BankAccount toAccount, double amount) {
    return createTransaction(fromAccount, toAccount, amount, TransactionType.TRANSFER);
  }

  public Transaction createTransaction(BankAccount fromAccount,
      BankAccount toAccount, double amount, TransactionType type) {
    String uuid = UUID.randomUUID().toString();
    LocalDateTime timestamp = LocalDateTime.now();

    return new Transaction(uuid, timestamp, fromAccount, toAccount, amount, type);
  }
}
