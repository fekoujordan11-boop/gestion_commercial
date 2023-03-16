package com.gestion_commerciale.gestion_produit.Models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;



@Entity
@Data
@NoArgsConstructor
public class Media {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private  String nom;
    private String tye;
    @Column(length = 50000000)
    private byte[] img;


    public Media(String nom, String tye, byte[] img) {
        this.nom = nom;
        this.tye = tye;
        this.img = img;
    }

}
