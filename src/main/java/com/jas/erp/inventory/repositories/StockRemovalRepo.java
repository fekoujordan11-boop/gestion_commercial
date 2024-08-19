package com.jas.erp.inventory.repositories;

import com.jas.erp.inventory.models.StockRemoval;
import com.jas.erp.inventory.models.StocksEntry;
import com.jas.erp.produit.Models.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface StockRemovalRepo extends JpaRepository<StockRemoval,Long> {


    @Query("select sr from StockRemoval sr where sr.products = :prodId order by sr.outputDate desc ")
    List<StockRemoval> stocksRemovalList(Product prodId);
}
