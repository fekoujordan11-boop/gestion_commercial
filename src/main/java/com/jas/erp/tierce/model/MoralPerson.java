package com.jas.erp.tierce.model;

import com.jas.erp.base.model.BaseCompany;
import com.jas.erp.tierce.Enums.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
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
    @ManyToOne
    @JoinColumn(name = "parent_company_id")
    @NotNull(message = "parent company can't be null")
    private BaseCompany baseCompany;
    @Enumerated(EnumType.STRING)
    private Devise devise;
    @Enumerated(EnumType.STRING)
    private CompanyCategory companyCategory;
    @Enumerated(EnumType.STRING)
    private CompanyType companyType;
    @Enumerated(EnumType.STRING)
    private Regime regime;
    @Enumerated(EnumType.STRING)
    private Statuts status;
}
