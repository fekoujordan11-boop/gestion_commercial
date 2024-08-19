package com.jas.erp.produit.Models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.io.Serializable;
import java.sql.Date;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cat_id;
    @Column(unique = true, name = "cid")
    private String cid;
    private String description;
    @CreationTimestamp
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date createDate;
    @UpdateTimestamp
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date lastUpdate;
    private String name;
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Cat_properties>  cat_properties;

}


