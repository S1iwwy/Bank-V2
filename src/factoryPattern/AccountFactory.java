package factoryPattern;

import bankAccount.Account;
import bankAccount.CorporateAccount;
import bankAccount.SavingsAccount;
import bankAccount.StandardAccount;

public class AccountFactory {
    public static Account createAccount(AccountType accountType){
        return switch (accountType){
            case STANDARD -> new StandardAccount();
            case CORPORATE -> new CorporateAccount();
            case SAVINGS -> new SavingsAccount();
            default -> throw new IllegalArgumentException("Unknown account type" + accountType);
        };
    }
}
