package com.jas.erp.tierce.model;


import com.jas.erp.tierce.Enums.CompanyCategory;
import com.jas.erp.tierce.Enums.CompanyType;
import com.jas.erp.tierce.Enums.Devise;
import com.jas.erp.tierce.Enums.Regime;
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
public class Company {

    @Id
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String taxPayerNumber;
    private String raisonSocial;
    @CreationTimestamp
    @Temporal(TemporalType.DATE)
    @Column(updatable = false)
    private Date creationDate;
    @UpdateTimestamp
    @Temporal(TemporalType.DATE)
    private Date lastUpdateDate;
    private String logo;
    private String NUI;
    private String tradeRegister;
    private double tva;
    private String website;
    private String  description;
    @Enumerated(EnumType.STRING)
    private Devise devise;
    @Enumerated(EnumType.STRING)
    private CompanyCategory companyCategory;
    @Enumerated(EnumType.STRING)
    private CompanyType companyType;
    @Enumerated(EnumType.STRING)
    private Regime regime;

}
