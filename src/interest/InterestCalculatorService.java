package interest;

import accounts.*;

public class InterestCalculatorService {
  private static final double TAX_RATE = 0.15;

  public double CalculateInterest(SavingsAccount savingsAccount) {
    double grossInterest = savingsAccount.getBalance() * savingsAccount.getInterest();
    double netInterest = grossInterest - grossInterest * TAX_RATE;
    return netInterest;
  }
}
