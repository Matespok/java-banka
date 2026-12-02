import com.google.inject.Guice;
import com.google.inject.Injector;
import di.*;
import accounts.BankAccount;
import accounts.services.IBankAccountService;
import currency.CurrencyService;
import people.AccountOwner;
import people.AccountOwnerFactory;
import transfers.TransferService;

public class Main {
  public static void main(String[] args) {
    Injector injector = Guice.createInjector(new BankModule());
    App app;
    app = injector.getInstance(App.class);
    app.run();
  }
}
