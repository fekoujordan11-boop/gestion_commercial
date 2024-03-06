package com.jas.erp.user.service.impl;

import com.jas.erp.user.DTO.RoleDTO;
import com.jas.erp.user.model.Roles;
import com.jas.erp.user.repository.RoleRepository;
import com.jas.erp.user.service.services.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor

public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;


    @Override
    public Roles createNewRole(RoleDTO roleDTO) {
        Roles roles = new Roles();
        roles.setRoleName(roleDTO.getRoleName());
        roles.setRoleDescription(roleDTO.getRoleDescription());
        roleRepository.save(roles);
        return roles;
    }

    @Override
    public List<Roles> getAllRole() {
        return (List<Roles>) roleRepository.findAll();

    }
}
