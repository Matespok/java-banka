package interest;

import accounts.*;
import notifiers.ConsoleNotifier;

import java.util.*;

public class InterestAccountsService {
  private final ArrayList<BankAccount> accounts;

  public InterestAccountsService(ConsoleNotifier notifier, ArrayList<BankAccount> accounts) {
    this.accounts = savingAccounts(accounts);
  }

  public ArrayList<BankAccount> savingAccounts(ArrayList<BankAccount> sourceAccounts) {
    ArrayList<BankAccount> savingAccounts = new ArrayList<>();
    if (sourceAccounts == null) {
      return savingAccounts;
    }
    for (BankAccount bankAccount : sourceAccounts) {
      if (bankAccount instanceof SavingsAccount savingsAccount) {
        savingAccounts.add(savingsAccount);
      }
    }
    return savingAccounts;
  }

  public ArrayList<BankAccount> getAccounts() {
    return new ArrayList<>(this.accounts);
  }
}
