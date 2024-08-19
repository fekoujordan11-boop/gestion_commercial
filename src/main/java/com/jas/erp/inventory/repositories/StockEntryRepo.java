package com.jas.erp.inventory.repositories;

import com.jas.erp.inventory.Response.StockEntryResponse;
import com.jas.erp.inventory.models.StocksEntry;
import com.jas.erp.produit.Models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface StockEntryRepo extends JpaRepository<StocksEntry,Long> {

    @Query("select se from StocksEntry se where se.products = :prodId order by se.entryDate desc ")
    List<StocksEntry> findProdByStock(Product prodId);
}
