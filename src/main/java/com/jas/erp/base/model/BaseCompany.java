package com.jas.erp.base.model;

import com.jas.erp.license.models.TypeLicense;
import com.jas.erp.tierce.Enums.*;
import com.jas.erp.tierce.model.MoralPerson;
import com.jas.erp.tierce.model.Person;
import com.jas.erp.user.model.UserEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@AllArgsConstructor
@Data
@NoArgsConstructor
public class BaseCompany {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String taxPayerNumber;
    private String raisonSocial;
    @CreationTimestamp
    @Temporal(TemporalType.DATE)
    @Column(updatable = false)
    private Date creationDate;
    @UpdateTimestamp
    @Temporal(TemporalType.DATE)
    private Date lastUpdateDate;
    private String logo;
    private String NUI;
    private String tradeRegister;
    private double tva;
    private String website;
    private String  description;
    //fichier de company
    private String fileRegister;
    @Enumerated(EnumType.STRING)
    private Devise devise;
    @OneToMany(mappedBy = "baseCompany")
    private List<MoralPerson> moralPersonList;
    @OneToMany(mappedBy = "baseCompany")
    private List<Person> person;

    @OneToMany(mappedBy = "baseCompany")
    private List<UserEntity> userEntity;

    @ManyToOne
    @JoinColumn(name = "type_licence", referencedColumnName = "id")
    private TypeLicense typeLicense;

    private CompanyCategory companyCategory;
    @Enumerated(EnumType.STRING)
    private CompanyType companyType;
    @Enumerated(EnumType.STRING)
    private Regime regime;
    @Enumerated(EnumType.STRING)
    private Statuts status;
}
