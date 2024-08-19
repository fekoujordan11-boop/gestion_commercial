package com.jas.erp.tierce.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.jas.erp.tierce.Enums.Statuts;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.sql.Date;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date birthday;
    private String function;
    private double monthSalary;
    private double netSalary;
    private String quality;
    private String service;
    private String socialNumber;
    @Enumerated(EnumType.STRING)
    private Statuts status;


}
