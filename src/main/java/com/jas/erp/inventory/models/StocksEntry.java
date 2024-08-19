package com.jas.erp.inventory.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.jas.erp.inventory.Enums.StockType;
import com.jas.erp.magasin.Entity.Magasin;
import com.jas.erp.produit.Models.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import reactor.util.annotation.Nullable;

import javax.persistence.*;
import java.sql.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StocksEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long EN_id;
    @CreationTimestamp
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date entryDate;
    private double sn_EntryQuantity;
    private int stockMinimum;
    private int stockMaximum;
    private double entryUnitPrice;
    private String reference;
    private double totalAmount;
    private String unit;
    @Enumerated(value = EnumType.STRING)
    private StockType type;


    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "wareHouse", referencedColumnName = "id")
    @JsonBackReference
    private Magasin magasin;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "produits", referencedColumnName = "pro_id")
    @JsonBackReference
    private Product products;

}
