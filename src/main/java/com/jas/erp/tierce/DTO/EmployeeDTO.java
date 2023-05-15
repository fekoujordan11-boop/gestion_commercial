package com.jas.erp.tierce.DTO;

import lombok.Data;

import java.util.Date;

@Data
public class EmployeeDTO {

    private long id;
    private Date birthday;
    private String function;
    private double monthsalary;
    private double netsalary;
    private String qualite;
    private String service;
    private String socialnumber;
}
