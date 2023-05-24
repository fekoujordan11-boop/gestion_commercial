package com.jas.erp.tierce.DTO;

import com.jas.erp.tierce.Enums.ContractType;
import lombok.Data;

import java.util.Date;

@Data
public class ContractDTO {

    private Long id;
    private double amount;
    private Date endDate;
    private Date startDate;
    private String reference;
    private ContractType contractType;
    private long emp_id;

}
