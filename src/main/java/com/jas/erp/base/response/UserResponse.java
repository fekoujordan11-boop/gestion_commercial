package com.jas.erp.base.response;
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
}
