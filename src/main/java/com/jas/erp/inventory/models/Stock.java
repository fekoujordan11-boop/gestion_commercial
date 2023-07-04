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
//    @OneToMany
//    private List<Product> products;
}
