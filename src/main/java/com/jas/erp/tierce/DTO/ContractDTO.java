package com.jas.erp.tierce.DTO;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.jas.erp.tierce.Enums.ContractType;
import lombok.Data;

import java.sql.Date;

@Data
public class ContractDTO {

    private long conId;
    private double amount;
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date endDate;
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date startDate;
    private ContractType contractType;


}
