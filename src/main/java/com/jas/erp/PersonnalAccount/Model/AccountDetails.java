package com.jas.erp.PersonnalAccount.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.jas.erp.PersonnalAccount.Enum.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import javax.persistence.*;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountDetails {

    @Id
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private double amount;
    private double balance;
    @CreationTimestamp
    @Column(updatable = false)
    private Date creationDate;
    @UpdateTimestamp
    private Date lastUpdate;
    private String invoiceNumber;
    private Date reportDate;
    private int transactionReason;
    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name = "pears_id", referencedColumnName = "id")
//    @JsonBackReference
    private PersonalAccount personalAccount;


}
