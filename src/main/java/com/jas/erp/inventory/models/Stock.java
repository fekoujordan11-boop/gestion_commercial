package com.jas.erp.inventory.models;

import com.jas.erp.inventory.Enums.StockType;
import com.jas.erp.magasin.Entity.Magasin;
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
//    @Enumerated(value = EnumType.STRING)
//    private StockType type;
//    @OneToOne(mappedBy = "stock")
//    private Magasin magasin;
//    private int alert;
//    private double maximumThreshold;
//    private double minimumThreshold;
//    private boolean perishable;
//    private Date perishableDate;

}
