package com.jas.erp.tierce.model;

import com.jas.erp.tierce.Enums.CompanyCategory;
import com.jas.erp.tierce.Enums.CompanyType;
import com.jas.erp.tierce.Enums.Devise;
import com.jas.erp.tierce.Enums.Statuts;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedDate;

import javax.persistence.*;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoralPerson {

    @Id
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String taxpayernumber;
    private String acronym;
    @CreationTimestamp
    @Temporal(TemporalType.DATE)
    @Column(updatable = false)
    private Date creatuionDate;
    @UpdateTimestamp
    @Temporal(TemporalType.DATE)
    private Date lastupdateDate;
    private String logo;
    private String NUI;
    private String traderegister;
    private double tva;
    private String website;
    private String  description;

    private Devise devise;
    private CompanyCategory companyCategory;
    private CompanyType companyType;
    private Statuts statuts;

}
