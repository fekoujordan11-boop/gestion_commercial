package com.jas.erp.tierce.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.jas.erp.base.model.BaseCompany;
import com.jas.erp.tierce.Enums.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import javax.validation.constraints.NotNull;
import java.sql.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoralPerson {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String taxPayerNumber;
    private String socialReason;
    @CreationTimestamp
    @JsonFormat( pattern = "dd-MM-yyyy")
    @Column(updatable = false)
    private Date creationDate;
    @UpdateTimestamp
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date lastUpdateDate;
    private String logo;
    private String nui;
    private String tradeRegister;
    private double tva;
    private String website;
    private String  description;
    @ManyToOne
    @JoinColumn(name = "parent_company_id")
    //@NotNull(message = "parent company can't be null")
    private BaseCompany baseCompany;
    @Enumerated(EnumType.STRING)
    private Devise devise;
    @Enumerated(EnumType.STRING)
    private CompanyCategory companyCategory;
    @Enumerated(EnumType.STRING)
    private CompanyType companyType;
    @Enumerated(EnumType.STRING)
    private Regime regime;

}
