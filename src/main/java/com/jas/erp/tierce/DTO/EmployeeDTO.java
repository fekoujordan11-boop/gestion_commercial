package com.jas.erp.tierce.DTO;



import com.jas.erp.tierce.Enums.Statuts;
import lombok.Data;

import java.util.Date;

@Data
public class EmployeeDTO {

    private long id;
    private Date birthday;
    private String function;
    private double monthSalary;
    private double netSalary;
    private String qualite;
    private String service;
    private String socialNumber;
    private Statuts status;
}
