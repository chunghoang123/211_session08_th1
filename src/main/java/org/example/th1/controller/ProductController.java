package org.example.th1.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.th1.dto.InventorySummaryDto;
import org.example.th1.dto.StockRequest;
import org.example.th1.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping("/stock-in")
    public ResponseEntity<String> stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request) {

        productService.stockIn(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok("Nhập kho thành công: " + request.getQuantity() + " sản phẩm SKU=" + request.getSku());
    }

    @PostMapping("/stock-out")
    public ResponseEntity<String> stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request) {

        productService.stockOut(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok("Xuất kho thành công: " + request.getQuantity() + " sản phẩm SKU=" + request.getSku());
    }


    @GetMapping("/inspect")
    public ResponseEntity<InventorySummaryDto> inspectInventory(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {

        InventorySummaryDto summary = productService.inspectInventory(username, role);
        return ResponseEntity.ok(summary);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @PathVariable Long id) {

        productService.deleteProduct(id, username, role);
        return ResponseEntity.ok("Đã xóa sản phẩm ID=" + id);
    }
}
