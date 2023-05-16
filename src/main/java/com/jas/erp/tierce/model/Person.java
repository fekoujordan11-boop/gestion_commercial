package com.jas.erp.tierce.model;

import com.jas.erp.tierce.Enums.Statut;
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
public class Person {

    @Id
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String  bankAccountNumber;
    private String bankName ;
    private String con_email;
    private Double con_fixedPhonenumber;
    private Double con_mobilePhoneNumber;
    private Double con_mobilePhoneNumber2;
    private String professionnalEmail;
    private String description;
    private String gender;
    private Date id_cardDelivranceDate;
    private String idCardDumber;
    @CreationTimestamp
    private Date creation_date;
    @UpdateTimestamp
    private Date last_update;
    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String pseudo;
    private Statut statut;
}
