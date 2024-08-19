package com.jas.erp.tierce.Mappers;

import com.jas.erp.tierce.DTO.ContractDTO;
import com.jas.erp.tierce.model.Contract;
import com.jas.erp.tierce.model.Employee;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;


public interface ContractMappers {

    Contract mapToDTO(ContractDTO contractDTO, Employee employee);

    @Mapping(target = "conId", ignore = true)
    Contract mapToEntity(ContractDTO contractDTO, @MappingTarget Contract contract, Employee employee);

}
