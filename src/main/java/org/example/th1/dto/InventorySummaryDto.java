package org.example.th1.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class InventorySummaryDto {

    private Integer totalQuantity;
    private Double totalValue;
    private Integer totalProducts;
}
