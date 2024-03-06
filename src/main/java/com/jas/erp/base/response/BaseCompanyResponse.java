package com.jas.erp.base.response;

import com.jas.erp.license.models.TypeLicense;
import com.jas.erp.tierce.Enums.*;
import com.jas.erp.user.DTO.UserResponse;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Getter
@Setter
public class BaseCompanyResponse {
    private Long id;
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
    //fichier company
    private String fileRegister;

    private List<UserResponse> userEntity;
    private TypeLicense typeLicense;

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
