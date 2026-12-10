package transfers;

import java.util.ArrayList;
import java.util.List;

import com.google.inject.Inject;
import com.google.inject.Singleton;

import accounts.BankAccount;
import currency.CurrencyService;
import notifiers.Notifier;
import observers.Observer;
import observers.Subject;
import transfers.events.TransactionEvent;

@Singleton
public class TransferService implements Subject {

  private final TransactionFactory factory;
  private final CurrencyService currencyService;
  private final Notifier notifier;
  private final TransferLoggerService transferLoggerService;
  private final ArrayList<Transaction> transactions;
  private ArrayList<Observer> observers;

  @Inject
  public TransferService(
      TransactionFactory factory,
      CurrencyService currencyService,
      Notifier notifier,
      TransferLoggerService transferLoggerService) {
    this.factory = factory;
    this.currencyService = currencyService;
    this.notifier = notifier;
    this.transferLoggerService = transferLoggerService;
    this.transactions = new ArrayList<>();
    this.observers = new ArrayList<>();
  }

  @Override
  public void subscribe(Observer observer) {
    observers.add(observer);
  }

  @Override
  public void unsubscribe(Observer observer) {
    observers.remove(observer);
  }

  @Override
  public void notifyObservant(TransactionEvent event) {
    for (Observer observer : observers) {
      observer.update(event);
    }
  }

  public void transferMoney(double amount, BankAccount from, BankAccount to) {
    if (from == null || to == null) {
      notifier.notify("Transfer failed: Account must not be null");
      return;
    }
    if (!isPositiveAmount(amount)) {
      return;
    }
    try {
      from.substract(amount);
      double convertedAmount = currencyService.convert(amount, from.getCurrency(), to.getCurrency());
      to.add(convertedAmount);
      recordTransaction(from, to, amount, TransactionType.TRANSFER);
      notifyObservant(new TransactionEvent(TransactionType.DEPOSIT, to, amount, to.getBalance()));
    } catch (ArithmeticException e) {
      notifier.notify("Transfer failed: " + e.getMessage());
    }
  }

  public void deposit(BankAccount to, double amount) {
    if (to == null) {
      notifier.notify("Deposit failed: Account must not be null");
      return;
    }
    if (!isPositiveAmount(amount)) {
      return;
    }
    to.add(amount);
    recordTransaction(null, to, amount, TransactionType.DEPOSIT);
    notifyObservant(new TransactionEvent(TransactionType.DEPOSIT, to, amount, to.getBalance()));

  }

  public void withdraw(BankAccount from, double amount) {
    if (from == null) {
      notifier.notify("Withdrawal failed: Account must not be null");
      return;
    }
    if (!isPositiveAmount(amount)) {
      return;
    }
    try {
      from.substract(amount);
      recordTransaction(from, null, amount, TransactionType.WITHDRAWAL);
      notifyObservant(new TransactionEvent(TransactionType.WITHDRAWAL, from, amount, from.getBalance()));
    } catch (ArithmeticException e) {
      notifier.notify("Withdrawal failed: " + e.getMessage());
    }
  }

  public List<Transaction> getTransactions() {
    return new ArrayList<>(this.transactions);
  }

  private boolean isPositiveAmount(double amount) {
    if (amount <= 0) {
      notifier.notify("Positive amount only");
      return false;
    }
    return true;
  }

  private void recordTransaction(BankAccount from, BankAccount to, double amount, TransactionType type) {
    Transaction transaction = factory.createTransaction(from, to, amount, type);
    transactions.add(transaction);
    transferLoggerService.logTransfer(transaction);
  }
}
