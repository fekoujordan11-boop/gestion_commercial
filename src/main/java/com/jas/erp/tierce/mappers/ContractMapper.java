package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.ContractDTO;
import com.jas.erp.tierce.model.Contract;
import org.mapstruct.Mapper;

@Mapper
public interface ContractMapper {
    Contract mapToContractDTO(ContractDTO contractDTO);
    ContractDTO mapToContract(Contract contract);
}
