package people;

import com.google.inject.Inject;

public class AccountOwnerFactory {
  @Inject
  public AccountOwner createAccountOwner(String Name, String LastName) {
    return new AccountOwner(Name, LastName);
  }
}
