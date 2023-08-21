package com.jas.erp.produit.Repositories;

import com.jas.erp.inventory.DTO.ListeInventaire;
import com.jas.erp.inventory.models.StockRemoval;
import com.jas.erp.inventory.models.StocksEntry;
import com.jas.erp.produit.Models.Product;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Date;
import java.util.List;
import java.util.Optional;


@Repository
public interface ProductRepo extends JpaRepository<Product,Long>, ProductRepoCustum {

    List<Product> findAll(Specification<Product> specification);

    @Query("select se from StocksEntry se where se.products = :prod and se.SEN_EntryDate between :start and :end")
    List<StocksEntry> stocksEntryList(Product prod, Date start, Date end);

    @Query("select sr from StockRemoval sr where sr.products = :prod and sr.outputDate between :start and :end")
    List<StockRemoval> stockRemovalList(Product prod, Date start, Date end);

}
