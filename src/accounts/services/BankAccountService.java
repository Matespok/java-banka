package accounts.services;

import java.util.ArrayList;

import com.google.inject.Inject;
import com.google.inject.Singleton;

import accounts.*;
import people.*;

@Singleton
public class BankAccountService implements IBankAccountService {
  private final BankAccountFactory factory;
  private final ArrayList<BankAccount> bankAccounts;

  @Inject
  public BankAccountService(BankAccountFactory factory) {
    this.factory = factory;
    this.bankAccounts = new ArrayList<>();
  }

  @Override
  public BankAccount createStudentAccount(AccountOwner owner, String school) {
    BankAccount account = factory.createStudentAccount(owner, school);
    bankAccounts.add(account);
    return account;
  }

  @Override
  public BankAccount createBusinessAccount(AccountOwner owner, double withdrawFee) {
    BankAccount account = factory.createBusinessAccount(owner, withdrawFee);
    bankAccounts.add(account);
    return account;
  }

  @Override
  public BankAccount createCurrentAccount(AccountOwner owner, double overdraftLimit) {
    BankAccount account = factory.createCurrentAccount(owner, overdraftLimit);
    bankAccounts.add(account);
    return account;
  }

  @Override
  public BankAccount createSavingsAccount(AccountOwner owner, double interest) {
    BankAccount account = factory.createSavingBankAccount(owner, interest);
    bankAccounts.add(account);
    return account;
  }

  @Override
  public ArrayList<BankAccount> getBankAccounts() {
    return new ArrayList<>(this.bankAccounts);
  }
}
