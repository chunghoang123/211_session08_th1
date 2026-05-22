package org.example.th1.service;

import lombok.RequiredArgsConstructor;
import org.example.th1.dto.InventorySummaryDto;
import org.example.th1.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;


    public void stockIn(String sku, int quantity, String username, String role) {
        int updated = productRepository.increaseQuantity(sku, quantity);
        if (updated == 0) {
            throw new RuntimeException("Không tìm thấy sản phẩm với SKU: " + sku);
        }
    }


    public void stockOut(String sku, int quantity, String username, String role) {
        int updated = productRepository.decreaseQuantity(sku, quantity);
        if (updated == 0) {
            throw new RuntimeException(
                "Xuất kho thất bại: SKU '" + sku + "' không tồn tại hoặc tồn kho không đủ (yêu cầu: " + quantity + ")."
            );
        }
    }


    public InventorySummaryDto inspectInventory(String username, String role) {
        Integer totalQty   = productRepository.sumAllQuantities();
        Double  totalValue = productRepository.sumAllValues();
        int     totalProds = (int) productRepository.count();
        return new InventorySummaryDto(totalQty, totalValue, totalProds);
    }

    public void deleteProduct(Long id, String username, String role) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy sản phẩm với ID: " + id);
        }
        productRepository.deleteById(id);
    }
}
