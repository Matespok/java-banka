package transfers;

import java.util.ArrayList;
import java.util.List;

import com.google.inject.Singleton;

@Singleton
public class TransferLoggerService {
  private final List<Transaction> allTransfers = new ArrayList<>();

  public void logTransfer(Transaction transactionToLog) {
    allTransfers.add(transactionToLog);
    System.out.println(transactionToLog);
  }

  public List<Transaction> getAllTransfers() {
    return new ArrayList<>(allTransfers);
  }
}
