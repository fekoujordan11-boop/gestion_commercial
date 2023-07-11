package com.jas.erp.inventory.repositories;

import com.jas.erp.inventory.models.StockInventory;
import com.jas.erp.inventory.models.StockRemoval;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockInventoryRepository extends JpaRepository<StockInventory,Long> {
}
