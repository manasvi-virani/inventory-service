package com.muvecommerce.inventory_service.repository;

import com.muvecommerce.inventory_service.dto.InventoryResponse;
import com.muvecommerce.inventory_service.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InventoryRepository extends JpaRepository<Inventory,Long> {

    List<Inventory> findBySkuCodeIn(List<String> sku_code);
}
