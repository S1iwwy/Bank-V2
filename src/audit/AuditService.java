package audit;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class AuditService {
    public List<TransferReceipt> findLargeSuccessfulTransfer(List<TransferReceipt> receipts) {
        return receipts.stream()
                .filter(receipt -> receipt.isSuccessful()
                        && receipt.amount().compareTo(BigDecimal.valueOf(10000)) > 0)
                .toList();
    }

    public Set<String> getUniqueFailedSourceAccountNumbers(List<TransferReceipt> receipts) {
        return receipts.stream().filter(receipt -> !receipt.isSuccessful())
                .map(receipt -> receipt.sourceAccount().getAccountNumber())
                .collect(Collectors.toSet())
                ;
    }

    public BigDecimal calculateTotalSuccessfulTransfersAmount(List<TransferReceipt> receipts) {
        return receipts.stream()
                .filter(receipt -> receipt.isSuccessful())
                .map(receipt -> receipt.amount())
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
