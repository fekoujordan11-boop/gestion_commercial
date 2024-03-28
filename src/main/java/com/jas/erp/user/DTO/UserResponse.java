package com.jas.erp.user.DTO;

import com.jas.erp.base.response.BaseCompanyResponse;
import com.jas.erp.user.model.Roles;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
public class UserResponse {
    private Long id;
    private String email;
    private String userFirstName;
    private String userLastName;
    private Date creationDate;
    private List<Roles> rolesIds;
    private BaseCompanyResponse baseCompany;

    public void addRole(Roles roles) {
        if (rolesIds == null) {
            rolesIds = new ArrayList<>();
        }
        rolesIds.add(roles);

    }
}
