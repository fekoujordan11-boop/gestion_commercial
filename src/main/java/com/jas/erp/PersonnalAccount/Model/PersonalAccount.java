package com.jas.erp.PersonnalAccount.Model;



import com.fasterxml.jackson.annotation.JsonBackReference;
import com.jas.erp.tierce.model.RolePerson;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import javax.persistence.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PersonalAccount {

    @Id
    @Column(nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String accountName;
    private String accountNumber;
    @CreationTimestamp
    @Column(updatable = false)
    private Date creationDate;
    @UpdateTimestamp
    private Date lastUpdate;
//    private String creatorName;
    private double currentBalance;
    private double initialBalance;
    private String reference;
    @OneToMany(mappedBy = "personalAccount")
//    @JsonManagedReference
    private List<AccountDetails> accountDetails = new ArrayList<>();

    @OneToOne
    @JoinColumn(name = "role_id")
    private RolePerson rolePerson;

}
