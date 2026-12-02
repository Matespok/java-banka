package di;

import accounts.services.BankAccountService;
import accounts.services.IBankAccountService;
import notifiers.*;
import accounts.*;
import com.google.inject.AbstractModule;

import notifiers.Notifier;

public class BankModule extends AbstractModule {
    @Override
    protected void configure() {
        bind(Notifier.class).to(ConsoleNotifier.class);
        bind(IBankAccountService.class).to(BankAccountService.class);
    }
}
