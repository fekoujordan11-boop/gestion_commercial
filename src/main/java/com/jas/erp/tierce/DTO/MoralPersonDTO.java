package com.jas.erp.tierce.DTO;

import com.jas.erp.tierce.Enums.CompanyCategory;
import com.jas.erp.tierce.Enums.CompanyType;
import com.jas.erp.tierce.Enums.Regime;
import com.jas.erp.tierce.Enums.Statuts;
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
    private String raisonSocial;
    private Date creationDate;
    private Date lastUpdateDate;
    private String logo;
    private String nui;
    private String tradeRegister;
    private double tva;
    private String website;
    private String  description;
    private CompanyCategory companyCategory;
    private CompanyType companyType;
    private Regime regime;
    private Statuts statuts;
}
