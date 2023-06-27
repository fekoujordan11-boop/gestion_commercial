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
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private Date birthday;
    private String function;
    private double monthSalary;
    private double netSalary;
    private String qualité;
    private String service;
    private String socialNumber;
    @Enumerated(EnumType.STRING)
    private Statuts statuts;
    @OneToOne(mappedBy = "person")
    private RolePerson rolePerson;

}
