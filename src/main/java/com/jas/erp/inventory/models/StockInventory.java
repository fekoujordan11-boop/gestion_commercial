package com.jas.erp.inventory.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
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
    private Long id;
    private String observations;
    private String reference;
    @CreationTimestamp
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date creationDate;
    private Double stockDifference;

    @UpdateTimestamp
    private Date lastUpdate;


    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "products", referencedColumnName = "pro_id")
    @JsonBackReference
    private Product products;

}
