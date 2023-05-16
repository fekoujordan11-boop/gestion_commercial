package com.jas.erp.magasin.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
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
public class Section {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int sec_id;
    @Column(updatable = false)
    private String sec_code;
    private String sec_manager;
    @Column(length = 1000)
    private String sec_description;
    @Temporal(TemporalType.DATE)
    @CreationTimestamp
    @Column(updatable = false)
    private Date sec_creationdate;
    @Temporal(TemporalType.DATE)
    @UpdateTimestamp
    private Date sec_lastupdate;

    @ManyToOne
    @JoinColumn(name = "magasin", referencedColumnName = "str_id")
    @JsonManagedReference
    private Magasin magasin;

    @OneToMany(mappedBy = "section")
    @JsonBackReference
    private List<StoreColumn> storecolumn;

}
