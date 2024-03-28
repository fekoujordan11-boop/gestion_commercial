package com.jas.erp.user.DTO;

import lombok.Data;

import java.util.Set;

@Data
public class UserUpdateResponse {

    private String email;
    private String userFirstName;
    private String userLastName;
    private Set<Long> roleIds;
}
