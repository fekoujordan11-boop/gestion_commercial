package com.gestion_commerciale.gestion_produit.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;




@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Productline {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long line_id;
   // private Date deliveryDate;
    private int number;
    private float quantity;
    private String supplier;
}
