package com.jas.erp.inventory.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.jas.erp.inventory.Enums.StockType;
import com.jas.erp.magasin.Entity.Magasin;
import com.jas.erp.produit.Models.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import javax.persistence.*;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StocksEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long EN_id;
//    @CreationTimestamp
    private Date SEN_EntryDate;
    private double SN_EntryQuantity;
    private int stock_minimum;
    private int stock_maximum;
    private double SN_EntryUnitPrice;
    private String reference;
    private double SEN_TotalAmount;
    private String SEN_Unit;
    @Enumerated(value = EnumType.STRING)
    private StockType type;
//    @ManyToOne(fetch=FetchType.LAZY)
//    @JoinColumn(name = "stock", referencedColumnName = "STK_id")
//    @JsonBackReference
//    private Stock stock;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "wareHouse", referencedColumnName = "id")
    @JsonBackReference
    private Magasin magasin;



    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "produits", referencedColumnName = "pro_id")
    @JsonBackReference
    private Product products;

}
