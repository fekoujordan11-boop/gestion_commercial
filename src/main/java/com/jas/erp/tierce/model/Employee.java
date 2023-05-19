package com.jas.erp.tierce.model;

import com.jas.erp.tierce.Enums.Statuts;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Employee {

    @Id
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private Date birthday;
    private String function;
    private double monthsalary;
    private double netsalary;
    private String qualite;
    private String service;
    private String socialnumber;
    private Statuts statuts;

}
