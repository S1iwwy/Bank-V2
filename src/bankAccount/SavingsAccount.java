package bankAccount;

import transfer.*;

import java.math.BigDecimal;

public class SavingsAccount extends Account {
    public SavingsAccount() {
        this.accountNumber = generateAccountNumber();
        this.balance = BigDecimal.ZERO;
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

        if (amount.compareTo(BigDecimal.valueOf(10000)) >= 0) {
            throw new WithdrawalLimitException("Amount can't be grater than 10 000 in one transakcion");
        }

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
