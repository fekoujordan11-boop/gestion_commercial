package com.jas.erp.tierce.DTO;

import com.jas.erp.tierce.Enums.CompanyCategory;
import com.jas.erp.tierce.Enums.CompanyType;
import com.jas.erp.tierce.Enums.Statuts;
import lombok.Data;

import java.util.Date;

@Data
public class MoralPersonDTO {

    private long id;
    private String taxpayernumber;
    private String acronym;
    private Date creatuionDate;
    private Date lastupdateDate;
    private String logo;
    private String NUI;
    private String traderegister;
    private double tva;
    private String website;
    private String  description;
    private CompanyCategory companyCategory;
    private CompanyType companyType;
    private Statuts statuts;
}
