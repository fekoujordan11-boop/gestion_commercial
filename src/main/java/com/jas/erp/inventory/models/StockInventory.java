package com.jas.erp.inventory.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.jas.erp.produit.Models.Product;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import javax.persistence.*;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StockInventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long STI_id;
    private String observations;
    private String reference;
    @CreationTimestamp
    private Date creationDate;
    private Double stockDifference;
//    private int inputQuantity;
//    private String entrySLIREF;
    @UpdateTimestamp
    private Date lastUpdate;
//    private double RemovalSlipId;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "products", referencedColumnName = "pro_id")
    @JsonBackReference
    private Product products;

}
