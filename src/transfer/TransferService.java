package transfer;
import bankAccount.*;
import notification.NotificationService;

import java.math.BigDecimal;

public class TransferService {

    private final NotificationService notificationService;

    public TransferService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public  void transfer(Account from, Account to, BigDecimal amount) {

        if (amount == null) {
            throw new IllegalArgumentException("Amount is null");
        }
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new TransferException("Amount must be greater than zero");
        }

        if (from.isLocked()) {
            throw new LockedAccountException(from.getAccountNumber() + " is locked");
        }

        if (to.isLocked()){
            throw new LockedAccountException(to.getAccountNumber() + " is locked");
        }

        from.withdraw(amount);
        to.deposit(amount);
        notificationService.sendNotification(from.getAccountNumber(), "Transfer successful");
    }

}
