package com.jas.erp.tierce.Mappers;

import com.jas.erp.tierce.DTO.CustomerDTO;
import com.jas.erp.tierce.DTO.MoralPersonDTO;
import com.jas.erp.tierce.Response.CustomerResponse;
import com.jas.erp.tierce.Response.CustomerResponseUpdate;
import com.jas.erp.tierce.model.Customer;
import com.jas.erp.tierce.model.MoralPerson;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;


public interface CustomerMappers {

    Customer mapToDTO(CustomerDTO customerDTO);

    CustomerResponseUpdate mapToEntityUpdate(Customer customer);

    CustomerResponse mapToEntity(Customer customer);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "status", ignore = true)
    Customer mapToUpdate(CustomerDTO customerDTO, @MappingTarget Customer customer);


}
