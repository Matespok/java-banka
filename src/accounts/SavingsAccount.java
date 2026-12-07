package accounts;

import currency.Currency;
import people.*;

public class SavingsAccount extends BankAccount {
  private double interest;

  public double getInterest() {
    return this.interest;
  }

  public SavingsAccount(AccountOwner owner, double interest,
      double initBalance) {
    super(owner, initBalance);
    this.interest = interest;
  }

  public SavingsAccount(AccountOwner owner, double interest) {
    super(owner);
    this.interest = interest;
  }

  public SavingsAccount(AccountOwner owner, double interest, String uuid,
      String accountNumber) {
    super(owner, accountNumber, uuid);
    this.interest = interest;
  }

  public SavingsAccount(AccountOwner owner, double interest, String uuid,
      String accountNumber, Currency currency) {
    super(owner, accountNumber, uuid, currency);
    this.interest = interest;
  }

}
