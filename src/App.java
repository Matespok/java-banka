import com.google.inject.Inject;

import accounts.BankAccount;
import accounts.services.IBankAccountService;
import currency.CurrencyService;
import interests.*;
import notifiers.Notifier;
import observers.Observer;
import people.AccountOwner;
import people.AccountOwnerFactory;
import transfers.*;
import transfers.events.listeners.LargeTransactionListener;
import transfers.events.listeners.NotifierListener;
import transfers.events.listeners.TransactionLogListener;

public class App {

    private static final long INTEREST_INTERVAL_MS = 60_000L;

    private final IBankAccountService accountService;
    private final TransferService transferService;
    private final AccountOwnerFactory accountOwnerFactory;
    private final CurrencyService currencyService;
    private final InterestService interestService;
    private final Notifier notifier;

    @Inject
    public App(IBankAccountService accountService, TransferService transferService,
            AccountOwnerFactory accountOwnerFactory, CurrencyService currencyService,
            InterestService interestService, Notifier notifier) {
        this.accountService = accountService;
        this.transferService = transferService;
        this.accountOwnerFactory = accountOwnerFactory;
        this.currencyService = currencyService;
        this.interestService = interestService;
        this.notifier = notifier;
    }

    public void run() {
        transferService.subscribe(new TransactionLogListener());
        transferService.subscribe(new NotifierListener(notifier));
        transferService.subscribe(new LargeTransactionListener(1000));
        AccountOwner owner2 = new AccountOwner("Bela", "Kovacs"); // Before :D
        AccountOwner owner1 = accountOwnerFactory.createAccountOwner("Jánoš", "Kredenc"); // After

        BankAccount businessAccount = accountService.createBusinessAccount(owner1, 0.05);
        BankAccount studentAccount = accountService.createStudentAccount(owner2, "BME");

        transferService.deposit(businessAccount, 5000);
        transferService.deposit(studentAccount, 1000);

        transferService.transferMoney(500, businessAccount, studentAccount);

        printBalance("Zůstatek business", businessAccount, currencyService);
        printBalance("Zůstatek student", studentAccount, currencyService);

        BankAccount savingsAccount = accountService.createSavingsAccount(owner2, 0.05);
        BankAccount savingsAccount1 = accountService.createSavingsAccount(owner1, 0.04);
        transferService.deposit(savingsAccount, 500);
        transferService.deposit(savingsAccount1, 250);

        while (true) {
            interestService.applyInterest();
            printBalance("Zůstatek spořicí 1", savingsAccount, currencyService);
            printBalance("Zůstatek spořicí 2", savingsAccount1, currencyService);

            try {
                Thread.sleep(INTEREST_INTERVAL_MS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    private static void printBalance(String label, BankAccount account, CurrencyService currencyService) {
        currency.Currency curr = account.getCurrency();
        currency.Currency other = (curr == currency.Currency.EUR) ? currency.Currency.CZK : currency.Currency.EUR;
        double converted = currencyService.convert(account.getBalance(), curr, other);
        System.out.printf("%s: %.2f %s (%s) | Přepočet: %.2f %s (%s)%n",
                label, account.getBalance(), curr.getSymbol(), curr, converted, other.getSymbol(), other);
    }
}
