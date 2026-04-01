package bankAccount;
import transfer.*;

import java.math.BigDecimal;

public class StandardAccount extends Account {

    public StandardAccount() {
        this.accountNumber = generateAccountNumber();
        this.balance = BigDecimal.ZERO;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    @Override
    public String getAccountNumber() {
        return accountNumber;
    }


    @Override
    public boolean isLocked() {
        return isLocked;
    }

    @Override
    public void withdraw(BigDecimal amount) {

        validateAmount(amount);


        if (this.balance.compareTo(amount) < 0 ) {
            throw new BalanceException("On this account"+ this.getAccountNumber() +" balance must be greater than " +
                    "amount to transfer difrence: " + balance.subtract(amount));
        }

        this.balance = this.balance.subtract(amount);
    }

    @Override
    public void deposit(BigDecimal amount) {

        validateAmount(amount);


        this.balance = this.balance.add(amount);
    }
}
