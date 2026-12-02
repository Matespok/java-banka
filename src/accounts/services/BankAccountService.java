package accounts.services;

import com.google.inject.Inject;
import com.google.inject.Singleton;

import accounts.*;
import people.*;

@Singleton
public class BankAccountService implements IBankAccountService {
  private final BankAccountFactory factory;

  @Inject
  public BankAccountService(BankAccountFactory factory) {
    this.factory = factory;
  }

  @Override
  public BankAccount createStudentAccount(AccountOwner owner, String school) {
    return factory.createStudentAccount(owner, school);
  }

  @Override
  public BankAccount createBusinessAccount(AccountOwner owner, double withdrawFee) {
    return factory.createBusinessAccount(owner, withdrawFee);
  }

  @Override
  public BankAccount createCurrentAccount(AccountOwner owner, double overdraftLimit) {
    return factory.createCurrentAccount(owner, overdraftLimit);
  }
}
