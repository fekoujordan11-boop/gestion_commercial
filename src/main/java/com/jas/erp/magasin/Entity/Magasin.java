package com.jas.erp.magasin.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.util.Date;
import java.util.List;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Magasin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int str_id;
    @Column(updatable = false)
    private String str_code;
    private String str_nom;
    private String str_manager;
    private String str_location;

    @Temporal(TemporalType.DATE)
    @CreationTimestamp
    @Column(updatable = false)
    private Date str_datecreation;
    @Temporal(TemporalType.DATE)
    @UpdateTimestamp
    private Date str_lastupdate;

    @OneToMany(mappedBy = "magasin")
    @JsonBackReference
    private List<Section> section;
}
