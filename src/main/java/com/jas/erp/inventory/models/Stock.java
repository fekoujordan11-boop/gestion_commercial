package com.jas.erp.inventory.models;

import com.jas.erp.inventory.Enums.StockType;
import com.jas.erp.produit.Models.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Stock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long STK_id;
    @Enumerated(value = EnumType.STRING)
    private StockType type;
    //    private String designation;
//    private double maximumThreshold;
//    private String minimumThreshold;
//    private String observation;
//    private boolean perishable;
//    private Date perishableDate;
//    private double quantity;
//    private String reference;
//    private String unit;
//    private double unitPrice;
//    @OneToMany
//    @JoinTable(name = "prod_stock", joinColumns = {@JoinColumn(name = "prod_id")},
//            inverseJoinColumns = {@JoinColumn(name = "STK_id")})
//    private List<Product> products;
}
