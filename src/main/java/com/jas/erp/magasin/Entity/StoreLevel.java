package com.jas.erp.magasin.Entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class StoreLevel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(updatable = false)
    private String codeL;
    private int number;
    @Column(length = 1000)
    private String description;
    @Temporal(TemporalType.DATE)
    @CreationTimestamp
    @Column(updatable = false)
    private Date dateCreation;
    @Temporal(TemporalType.DATE)
    @UpdateTimestamp
    private Date lastUpdate;

    @ManyToOne
    @JoinColumn(name = "storecol", referencedColumnName = "id")
    @JsonManagedReference
    private StoreColumn storeColumn;
}
