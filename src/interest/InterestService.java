package interest;

public class InterestService {
  private static InterestAccountsService interestAccountsService;

  public InterestService(InterestAccountsService interestAccountsService) {
    this.interestAccountsService = interestAccountsService;
  }
}
