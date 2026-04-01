package bankAccount;

import transfer.TransferException;

import java.math.BigDecimal;
import java.util.Random;

public abstract class Account {

    String accountNumber;
    BigDecimal balance;
    boolean isLocked = false;


    public void setAccountNumber(String accountNumber) {
        if (accountNumber == null || accountNumber.isBlank()) return;
        this.accountNumber = accountNumber;
    }

    public abstract String getAccountNumber();


    public abstract boolean isLocked();

    public abstract void withdraw(BigDecimal amount);

    public abstract void deposit(BigDecimal amount);

    protected final String generateAccountNumber() {
        String accountNumber = "";

        while (accountNumber.length() < 16) {
            Random random = new Random();
            int liczba = random.nextInt(57 - 48 + 1) + 48;
            accountNumber += liczba;
        }
        return accountNumber;
    }

    protected void validateAmount(BigDecimal amount) {

        if (amount == null) {
            throw new IllegalArgumentException("Amount is null");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new TransferException("Amount must be greater than zero");
        }
    }
}