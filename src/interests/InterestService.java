package interests;

import java.util.ArrayList;
import java.util.List;

import com.google.inject.Inject;
import com.google.inject.Singleton;

import accounts.BankAccount;
import accounts.SavingsAccount;
import accounts.services.IBankAccountService;
import notifiers.Notifier;
import transfers.TransferService;

@Singleton
public class InterestService {

  private final IBankAccountService accountService;
  private final InterestCalculatorService interestCalculatorService;
  private final TransferService transferService;
  private final Notifier notifier;

  @Inject
  public InterestService(
      IBankAccountService accountService,
      InterestCalculatorService interestCalculatorService,
      TransferService transferService,
      Notifier notifier) {
    this.accountService = accountService;
    this.interestCalculatorService = interestCalculatorService;
    this.transferService = transferService;
    this.notifier = notifier;
  }

  public void applyInterest() {
    List<SavingsAccount> savingsAccounts = getSavingsAccounts();
    for (SavingsAccount savingsAccount : savingsAccounts) {
      double grossInterest = interestCalculatorService.calculateInterest(savingsAccount);
      double tax = interestCalculatorService.calculateTax(grossInterest);
      double netInterest = interestCalculatorService.calculateNetInterest(savingsAccount);

      if (netInterest > 0) {
        notifier.notify(String.format(
            "Interest calculation for %s: gross=%.2f %s, tax=%.2f %s, net=%.2f %s",
            savingsAccount.getAccountNumber(),
            grossInterest, savingsAccount.getCurrency(),
            tax, savingsAccount.getCurrency(),
            netInterest, savingsAccount.getCurrency()));
        transferService.deposit(savingsAccount, netInterest);
      }
    }
  }

  private List<SavingsAccount> getSavingsAccounts() {
    List<SavingsAccount> result = new ArrayList<>();
    for (BankAccount account : accountService.getBankAccounts()) {
      if (account instanceof SavingsAccount) {
        result.add((SavingsAccount) account);
      }
    }
    return result;
  }
}
