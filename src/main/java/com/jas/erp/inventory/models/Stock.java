package com.jas.erp.inventory.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import javax.persistence.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Stock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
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
