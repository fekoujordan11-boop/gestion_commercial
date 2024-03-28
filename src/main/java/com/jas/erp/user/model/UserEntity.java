package com.jas.erp.user.model;


import com.jas.erp.base.model.BaseCompany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import javax.persistence.*;
import java.util.Date;
import java.util.Set;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
//    @Email(message = "enter a valid email")
    private String email;
    private String userFirstName;
    @Enumerated(EnumType.STRING)
    private Status Status;
    private String userLastName;
    @CreationTimestamp
    private Date creationDate;
    private String password;
    @Transient
    private String passwordConfirm;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "USER_ROLE",
            joinColumns = {
                    @JoinColumn(name = "USER_ID")
            },
            inverseJoinColumns = {
                    @JoinColumn(name = "ROLE_ID")
            }
    )
    private Set<Roles> roles;

    @ManyToOne
    @JoinColumn(name = "baseCompany", referencedColumnName = "id")
    private BaseCompany baseCompany;



}
