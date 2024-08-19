package com.jas.erp.tierce.DTO;

import com.jas.erp.tierce.Enums.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MoralPersonDTO {

    private long id;
    private String taxPayerNumber;
    private String socialReason;
    private Date creationDate;
    private Date lastUpdateDate;
    private String logo;
    private String nui;
    private String tradeRegister;
    private double tva;
    private String website;
    private String  description;
    private Devise devise;
    private CompanyCategory companyCategory;
    private CompanyType companyType;
    private Regime regime;

}
