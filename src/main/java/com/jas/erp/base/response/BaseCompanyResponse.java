package com.jas.erp.base.response;

import com.jas.erp.tierce.Enums.*;
import lombok.Getter;
import lombok.Setter;
import javax.persistence.*;
import java.util.Date;

@Getter
@Setter
public class BaseCompanyResponse {
    private String taxPayerNumber;
    private String raisonSocial;
    private Date creationDate;
    private Date lastUpdateDate;
    private String NUI;
    private double defaultTaxes;
    private String tradeRegister;
    private UserResponse userResponse;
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
