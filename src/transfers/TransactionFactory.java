package transfers;

import accounts.BankAccount;
import java.time.LocalDateTime;
import java.util.UUID;

import com.google.inject.Inject;

public class TransactionFactory {
  public Transaction createTransaction(BankAccount fromAccount,
      BankAccount toAccount, double amount) {
    String uuid = UUID.randomUUID().toString();
    LocalDateTime timestamp = LocalDateTime.now();

    return new Transaction(uuid, timestamp, fromAccount, toAccount, amount);
  }
}
