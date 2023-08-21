package com.jas.erp.inventory.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.jas.erp.inventory.Enums.StockMovementType;
import com.jas.erp.magasin.Entity.Magasin;
import com.jas.erp.produit.Models.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import javax.persistence.*;
import java.util.Date;

@Entity
@AllArgsConstructor
@Data
@NoArgsConstructor
public class StockRemoval {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long RM_id;
//    @CreationTimestamp
    private Date outputDate;
    private double BS_Price_output;
    private double BS_ask_quantity;
    private double BS_unit_outPut;
    private StockMovementType movementType;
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
