package com.jas.erp.user.DTO;


import lombok.Data;

import java.util.Date;
import java.util.Set;

@Data

public class UserDTO {

        private String email;
        private String userFirstName;
        private String userLastName;
        private Date creationDate;
        private String password;
        private String passwordConfirm;
        private Set<Long> roleIds;

    }


