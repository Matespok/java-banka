package accounts.services;

import java.util.ArrayList;

import com.google.inject.Inject;
import com.google.inject.Singleton;

import accounts.BankAccount;
import people.AccountOwner;

public interface IBankAccountService {
  BankAccount createStudentAccount(AccountOwner owner, String school);

  BankAccount createBusinessAccount(AccountOwner owner, double withdrawFee);

  BankAccount createCurrentAccount(AccountOwner owner, double overdraftLimit);

  BankAccount createSavingsAccount(AccountOwner owner, double interest);

  public ArrayList<BankAccount> getBankAccounts();
}
