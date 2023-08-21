package com.jas.erp.tierce.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.jas.erp.tierce.Enums.Statuts;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Contact {

    @Id
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String conEmail;
    private String conFixedPhoneNumber;
    private String conMobilePhoneNumber;
    private String conMobilePhoneNumber2;
    private String professionalEmail;
    @Enumerated(EnumType.STRING)
    private Statuts statuts;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "person_id",referencedColumnName = "id")
    @JsonBackReference
    private Person userId;
}
