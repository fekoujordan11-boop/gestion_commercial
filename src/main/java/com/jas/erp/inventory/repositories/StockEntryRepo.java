package com.jas.erp.inventory.repositories;

import com.jas.erp.inventory.models.StocksEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockEntryRepo extends JpaRepository<StocksEntry,Long> {
}
