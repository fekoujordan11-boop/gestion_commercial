package com.jas.erp.inventory.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.jas.erp.inventory.Enums.StockMovementType;
import com.jas.erp.magasin.Entity.Magasin;
import com.jas.erp.produit.Models.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.sql.Date;

@Entity
@AllArgsConstructor
@Data
@NoArgsConstructor
public class StockRemoval {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long RM_id;
    @CreationTimestamp
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date outputDate;
    private double priceOutput;
    private double bs_ask_quantity;
    private double unitOutPut;
    private StockMovementType movementType;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "wareHouse", referencedColumnName = "id")
    @JsonBackReference
    private Magasin magasin;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "produits", referencedColumnName = "pro_id")
    @JsonBackReference
    private Product products;
}
