package com.jas.erp.produit.Models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.jas.erp.inventory.models.StockRemoval;
import com.jas.erp.inventory.models.StocksEntry;
import com.jas.erp.produit.DTOS.ProductStatus;
import com.jas.erp.tierce.model.Person;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import reactor.util.annotation.Nullable;

import javax.persistence.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "pro_id")
public class Product {
    @Id
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long pro_id;
    @Column(length = 50000)
    private String description;
    private String designation;
    private double currentQuantity;
    private Double unitPrice;
    @Enumerated(EnumType.STRING)
    private ProductStatus productStatus;
    private Double purchasePrice;
    private Double wholeSalePrice;
    private Double sellingPrice;
    private Double profit;
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonManagedReference
    private Set<FileData> mediaList = new HashSet<>();
    @OneToMany
    @Nullable
    private List<Person> personList;
    @ManyToOne
    private Category category;

    @ManyToOne
    @Nullable
    private Iventory iventory;

    @OneToMany(mappedBy = "products", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<StocksEntry> stocksEntry;

    @OneToMany(mappedBy = "products", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<StockRemoval> stockRemoval;


    @OneToOne
    @Nullable
    private QrCode qrCode;

    @ManyToOne
    @Nullable
    private Level level;

    @ManyToOne
    @Nullable
    private Unit unit;

    @ManyToOne
    @Nullable
    private Productline productLine;
    private boolean perishable;
    private int state;
    private float minimumThreshold;
    private int stock_minimum;
    private int stock_maximum;

}
