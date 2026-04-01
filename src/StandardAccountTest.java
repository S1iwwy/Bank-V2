import bankAccount.StandardAccount;
import org.junit.jupiter.api.Test;
import transfer.BalanceException;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

public class StandardAccountTest {
    @Test
    public void shouldDepositMoneyCorrectly() {
        StandardAccount account = new StandardAccount();
        BigDecimal depositAmount = BigDecimal.valueOf(100);

        account.deposit(depositAmount);
        assertEquals(BigDecimal.valueOf(100), account.getBalance());
    }

    @Test
    public void shouldWithdrawMoneyCorrectly(){
        StandardAccount account = new StandardAccount();
        BigDecimal depositAmount = BigDecimal.valueOf(200);

        account.deposit(depositAmount);
        account.withdraw(BigDecimal.valueOf(50));

        assertEquals(BigDecimal.valueOf(150),  account.getBalance());
    }

    @Test
    public void shouldThrowBalanceExceptionWhenNotEnoughtMoney(){
        StandardAccount account = new StandardAccount();
        BigDecimal depositAmount = BigDecimal.valueOf(500);

        account.deposit(depositAmount);

        assertThrows(BalanceException.class, () -> account.withdraw(BigDecimal.valueOf(501)));
    }
}
