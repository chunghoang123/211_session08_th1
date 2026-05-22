package org.example.th1.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class StockRequest {

    @NotBlank(message = "SKU không được để trống")
    private String sku;

    @Positive(message = "Số lượng phải lớn hơn 0")
    private Integer quantity;
}
