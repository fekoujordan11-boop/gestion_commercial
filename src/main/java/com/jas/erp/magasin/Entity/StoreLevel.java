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
    private int stl_id;
    @Column(updatable = false)
    private int stl_code;
    private int stl_nombre;
    @Column(length = 1000)
    private String stl_description;
    @Temporal(TemporalType.DATE)
    @CreationTimestamp
    @Column(updatable = false)
    private Date stl_datecreation;
    @Temporal(TemporalType.DATE)
    @UpdateTimestamp
    private Date stl_lastupdate;

    @ManyToOne
    @JoinColumn(name = "storecol", referencedColumnName = "col_id")
    @JsonManagedReference
    private StoreColumn storeColumn;
}
