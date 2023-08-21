package com.jas.erp.magasin.Entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.jas.erp.tierce.model.RolePerson;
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
    private int id;
    @Column(updatable = false)
    private String codec;
    private String manager;
    @Column(length = 1000)
    private String description;
    @Temporal(TemporalType.DATE)
    @CreationTimestamp
    @Column(updatable = false)
    private Date creationDate;
    @Temporal(TemporalType.DATE)
    @UpdateTimestamp
    private Date lastUpdate;

    @ManyToOne
    @JoinColumn(name = "magasin", referencedColumnName = "id")
    @JsonManagedReference
    private Magasin magasin;

    @OneToMany(mappedBy = "section")
    @JsonBackReference
    private List<StoreColumn> storeColumn;

    @OneToOne
    private RolePerson rolePerson;

}
