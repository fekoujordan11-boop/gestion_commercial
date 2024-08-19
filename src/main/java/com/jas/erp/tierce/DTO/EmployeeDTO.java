package com.jas.erp.tierce.DTO;



import com.fasterxml.jackson.annotation.JsonFormat;
import com.jas.erp.tierce.Enums.Statuts;
import lombok.Data;

import java.sql.Date;

@Data
public class EmployeeDTO {

    private long id;
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date birthday;
    private String function;
    private double monthSalary;
    private double netSalary;
    private String quality;
    private String service;
    private String socialNumber;
    private Statuts status;
}
