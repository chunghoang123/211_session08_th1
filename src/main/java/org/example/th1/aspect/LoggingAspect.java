package org.example.th1.aspect;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.example.th1.entity.InventoryLog;
import org.example.th1.repository.InventoryLogRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
@Aspect
@Component
@RequiredArgsConstructor
public class LoggingAspect {

    private final InventoryLogRepository inventoryLogRepository;

    @AfterReturning(
        pointcut = "execution(* org.example.th1.service.ProductService.stockIn(..)) && args(sku, quantity, username, role)",
        returning = "result"
    )
    public void logStockIn(String sku, int quantity, String username, String role, Object result) {
        saveLog(username, "STOCK_IN", sku, quantity);
    }

    @AfterReturning(
        pointcut = "execution(* org.example.th1.service.ProductService.stockOut(..)) && args(sku, quantity, username, role)",
        returning = "result"
    )
    public void logStockOut(String sku, int quantity, String username, String role, Object result) {
        saveLog(username, "STOCK_OUT", sku, quantity);
    }

    private void saveLog(String username, String action, String sku, int quantity) {
        LocalDateTime now = LocalDateTime.now();
        String detail = String.format(
            "[%s] - User: %s performed %s successfully. Quantity changed: %d (SKU: %s)",
            now, username, action, quantity, sku
        );
        InventoryLog log = new InventoryLog(null, now, username, action, detail);
        inventoryLogRepository.save(log);
    }
}
