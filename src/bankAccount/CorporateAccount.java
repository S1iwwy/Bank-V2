package bankAccount;

import transfer.BalanceException;
import transfer.LockedAccountException;
import transfer.TransferException;

import java.math.BigDecimal;

public class CorporateAccount extends Account {

    public CorporateAccount() {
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

        if (this.balance.compareTo(amount.add(BigDecimal.valueOf(5))) < 0 ) {
            throw new BalanceException("On this account"+ this.getAccountNumber() +" balance must be greater than " +
                    "amount to transfer difrence: " + balance.subtract(amount));
        }

        this.balance = this.balance.subtract(amount).subtract(BigDecimal.valueOf(5));
    }

    @Override
    public void deposit(BigDecimal amount) {

        validateAmount(amount);


        this.balance = this.balance.add(amount);
    }
}
