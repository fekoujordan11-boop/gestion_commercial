package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.RoleDTO;
import com.jas.erp.tierce.model.RolePerson;
import org.mapstruct.Mapper;

@Mapper
public interface RolePersonMapper {
    RolePerson mapToRolePersonDTO(RoleDTO roleDTO);
    RoleDTO mapToRolePerson(RolePerson rolePerson);
}
