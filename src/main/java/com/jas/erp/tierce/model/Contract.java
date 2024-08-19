package com.jas.erp.tierce.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.jas.erp.tierce.Enums.ContractType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.sql.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Contract {

    @Id
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long conId;
    private double amount;
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date endDate;
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date startDate;
    private String reference;
    @Enumerated(EnumType.STRING)
    private ContractType contractType;
    @ManyToOne
    @JoinColumn(name="employee_id", nullable=false)
    private Employee employee;
}
