package interests;

import com.google.inject.Singleton;

import accounts.SavingsAccount;

@Singleton
public class InterestCalculatorService {

  private static final double DEFAULT_TAX_RATE = 0.15;

  public double calculateInterest(SavingsAccount account) {
    if (account == null) {
      throw new IllegalArgumentException("Savings account must not be null");
    }
    if (account.getBalance() <= 0 || account.getInterest() <= 0) {
      return 0.0;
    }
    return account.getBalance() * account.getInterest();
  }

  public double calculateTax(double interestAmount) {
    if (interestAmount <= 0) {
      return 0.0;
    }
    return interestAmount * DEFAULT_TAX_RATE;
  }

  public double calculateNetInterest(SavingsAccount account) {
    double interest = calculateInterest(account);
    double tax = calculateTax(interest);
    return interest - tax;
  }
}
