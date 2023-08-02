package com.jas.erp.inventory.repositories;

import com.jas.erp.inventory.models.StockInventory;
import com.jas.erp.inventory.models.StockRemoval;
import com.jas.erp.produit.Models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.sql.Date;
import java.util.List;

@Repository
public interface StockInventoryRepository extends JpaRepository<StockInventory,Long> {


}
