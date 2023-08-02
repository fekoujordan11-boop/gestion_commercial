package com.jas.erp.PersonnalAccount.DTO;

import com.jas.erp.tierce.DTO.RoleDTO;
import com.jas.erp.tierce.model.RolePerson;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Data
public class PersonnalAccountDTO {

    private Long id;
    private String accountName;
    private String accountNumber;
//    private String creatorName;
    private double currentBalance;
    private double initialBalance;
    private String reference;
    private long rolePerson;
    private List<AccountDetailsDTO> accountDetail = new ArrayList<>();


}
