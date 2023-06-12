package com.jas.erp.tierce.model;

import com.jas.erp.tierce.Enums.ContractType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Contract {

    @Id
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double amount;
    private Date endDate;
    private Date startDate;
    private String reference;
    @Enumerated(EnumType.STRING)
    private ContractType contractType;
    @ManyToOne @JoinColumn(name="employee_id", nullable=false)
    private Employee employee_id;
}
