package com.jas.erp.base.response;

import com.jas.erp.tierce.Enums.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.util.Date;

@Getter
@Setter
public class BaseCompanyResponse {
    private String taxPayerNumber;
    private String raisonSocial;
    @CreationTimestamp
    private Date creationDate;
    @UpdateTimestamp
    private Date lastUpdateDate;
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
    @Enumerated(EnumType.STRING)
    private Statuts status;
}
