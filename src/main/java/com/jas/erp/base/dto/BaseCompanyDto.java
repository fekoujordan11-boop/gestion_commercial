package com.jas.erp.base.dto;



import com.jas.erp.tierce.Enums.*;
import com.jas.erp.user.DTO.UserDTO;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Getter
@Setter
public class BaseCompanyDto {

    private String taxPayerNumber;
    private String raisonSocial;
    @CreationTimestamp
    @Temporal(TemporalType.DATE)
    @Column(updatable = false)
    private Date creationDate;
    @UpdateTimestamp
    @Temporal(TemporalType.DATE)
    private Date lastUpdateDate;
    //numero du contribuable
    private String NUI;
    private String tradeRegister;
    private double tva;
    private String website;
    private String  description;
    private String fileRegister;

    private List<UserDTO> userEntity;
    private Long typeLicenseDTO;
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
