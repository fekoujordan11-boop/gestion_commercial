package com.jas.erp.produit.Models;

import com.jas.erp.inventory.models.Stock;
import com.jas.erp.inventory.models.StockRemoval;
import com.jas.erp.inventory.models.StocksEntry;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


import javax.persistence.*;
import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    @Id
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long pro_id ;
    private String description;
    private String designation;
    private Double currentQuantity;
    private String mark;
    private boolean perishable;
    private int state;
    private float minimumThreshold;
    private Double unitPrice;
    private String reference;
    private int stock_minimum;
    private int stock_maximum;
    @Lob
    private byte[] qrCode;
    @ManyToOne
    private Category category;
    @ManyToOne
    private Level level;
    @ManyToOne
    private Unit unit;
    @ManyToOne
    private Productline productLine;
    @ManyToOne
    private Iventory iventory;

    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinTable(name = "prod_media", joinColumns = {@JoinColumn(name = "prod_id")},
            inverseJoinColumns = {@JoinColumn(name = "media_id")})
    private Set<Media>  media;

    @OneToOne(mappedBy = "products")
    private StocksEntry stocksEntry;
    @OneToOne(mappedBy = "products")
    private StockRemoval stockRemoval;
//
//    @ManyToOne
//    private Stock stock;
//
//    @OneToOne
//    private QrCode qrCode;

}
