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
public class StoreColumn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int col_id;
    @Column(updatable = false)
    private int col_code;
    @Column(length = 1000)
    private String col_description;
    @Temporal(TemporalType.DATE)
    @CreationTimestamp
    @Column(updatable = false)
    private Date col_creationdate;
    @Temporal(TemporalType.DATE)
    @UpdateTimestamp
    private Date col_lastupdate;

    @ManyToOne
    @JoinColumn(name = "section", referencedColumnName = "sec_id")
    @JsonManagedReference
    private Section section;

    @OneToMany(mappedBy = "storeColumn")
    @JsonBackReference
    private List<StoreLevel> storelevel;
}
