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

//    @Query("SELECT p.designation,p.reference,p.stock_minimum,p.stock_maximum,p.currentQuantity,se,sr FROM Product p JOIN StocksEntry se ON se.products.pro_id = p.pro_id JOIN StockRemoval sr ON sr.products.pro_id = p.pro_id WHERE p.pro_id= :proId AND se.SEN_EntryDate>= :start AND  sr.outputDate >= :end")
//    List<Product> inventStock(long proId, LocalDate start , LocalDate end);

//    @Query("select p.designation,p.reference,se,sr FROM Product p JOIN StocksEntry se ON se.products.pro_id = p.pro_id  JOIN StockRemoval sr ON sr.products.pro_id = p.pro_id WHERE p.pro_id=:proId  AND se.SEN_EntryDate between :start and :end  AND sr.outputDate between :start and :end")
//    Product inventStock(long proId, Date start, Date end);

    @Query("select se from StocksEntry se where se.products = :prod and se.SEN_EntryDate between :start and :end")
    List<StocksEntry> stocksEntryList(Product prod, Date start, Date end);

    @Query("select sr from StockRemoval sr where sr.products = :prod and sr.outputDate between :start and :end")
    List<StockRemoval> stockRemovalList(Product prod, Date start, Date end);

//    @Query(value = "SELECT NEW com.jas.erp.inventory.DTO.ListeInventaire(p.pro_id,p.designation,p.reference,p.stock_maximum,p.stock_minimum,sr.outputDate,sr.BS_Price_output,sr.BS_unit_outPut,sr.BS_ask_quantity,se.SEN_EntryDate,se.SN_EntryQuantity,se.SN_EntryUnitPrice,se.SEN_TotalAmount) FROM Product p JOIN StocksEntry se ON se.products.pro_id = p.pro_id  JOIN StockRemoval sr ON sr.products.pro_id = p.pro_id WHERE p.pro_id=:proId  AND se.SEN_EntryDate >= :start  AND sr.outputDate <= :end ")
//    ListeInventaire invent(long proId, Date start, Date end);
}
//    SELECT p.designation,p.reference,p.stock_minimum,p.stock_maximum,p.current_quantity,se,sr FROM product p JOIN Stocks_Entry se ON se.produits = p.pro_id  JOIN Stock_Removal sr ON sr.produits = p.pro_id WHERE p.pro_id= 3 AND se.sen_entry_date >= '2023-02-14' AND sr.output_date <= '2023-03-21'
//        select se,sr FROM product p JOIN Stocks_Entry se ON se.produits = p.pro_id  JOIN Stock_Removal sr ON sr.produits = p.pro_id WHERE p.pro_id= 3 AND se.sen_entry_date >= '2023-02-14' AND sr.output_date <= '2023-03-21'
