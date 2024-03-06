package com.jas.erp.user.service.services;


import com.jas.erp.user.DTO.RoleDTO;
import com.jas.erp.user.model.Roles;

import java.util.List;

public interface RoleService {

    Roles createNewRole(RoleDTO roleDTO);
    List<Roles> getAllRole();
}
