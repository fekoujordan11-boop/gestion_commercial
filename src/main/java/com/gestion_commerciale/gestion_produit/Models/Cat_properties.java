package com.gestion_commerciale.gestion_produit.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cat_properties {
    @Id
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int prop_id ;
    private String key;
    private String range;
    private String name;
    private String mark;
    private String color;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category",referencedColumnName = "cid")
    @JsonBackReference
    public Category category;
}
