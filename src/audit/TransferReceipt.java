package audit;

import bankAccount.Account;

import java.math.BigDecimal;

public record TransferReceipt(
        String transaciodID,
        Account sourceAccount,
        Account destinationAccount,
        BigDecimal amount,
        boolean isSuccessful
){}
