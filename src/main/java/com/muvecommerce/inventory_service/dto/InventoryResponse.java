package com.muvecommerce.inventory_service.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class InventoryResponse {
    private
    String skuCode;
    private boolean isInStock;
//    private Integer quantity;

}
