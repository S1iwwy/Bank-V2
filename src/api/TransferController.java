package api;

import org.springframework.web.bind.annotation.*;
import transfer.TransferService;
import bankAccount.Account;
import bankAccount.StandardAccount;
import java.math.BigDecimal;



@RestController
@RequestMapping("/api/transfers")
public class TransferController {

    private final TransferService transferService;

    public TransferController(TransferService transferService) {
        this.transferService = transferService;
    }

    @PostMapping
    public String makeTransfer(@RequestBody TransferRequest request){

        Account fromAcc = new StandardAccount();
        Account toAcc = new StandardAccount();
        fromAcc.setAccountNumber(request.fromAccountNumber());
        toAcc.setAccountNumber(request.toAccountNumber());
        fromAcc.deposit(request.amount());
        transferService.transfer(fromAcc, toAcc, request.amount());
        return "Transfer successful";
    }




}
