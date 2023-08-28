package com.jas.erp.tierce.mappers;

import com.jas.erp.tierce.DTO.ContractDTO;
import com.jas.erp.tierce.model.Contract;

import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2023-08-29T03:57:31+1400",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.5 (Amazon.com Inc.)"
)
public class ContractMapperImpl implements ContractMapper {

    @Override
    public Contract mapToContractDTO(ContractDTO contractDTO) {
        if ( contractDTO == null ) {
            return null;
        }

        Contract contract = new Contract();

        contract.setId( contractDTO.getId() );
        contract.setAmount( contractDTO.getAmount() );
        contract.setEndDate( contractDTO.getEndDate() );
        contract.setStartDate( contractDTO.getStartDate() );
        contract.setReference( contractDTO.getReference() );
        contract.setContractType( contractDTO.getContractType() );

        return contract;
    }

    @Override
    public ContractDTO mapToContract(Contract contract) {
        if ( contract == null ) {
            return null;
        }

        ContractDTO contractDTO = new ContractDTO();

        contractDTO.setId( contract.getId() );
        contractDTO.setAmount( contract.getAmount() );
        contractDTO.setEndDate( contract.getEndDate() );
        contractDTO.setStartDate( contract.getStartDate() );
        contractDTO.setReference( contract.getReference() );
        contractDTO.setContractType( contract.getContractType() );

        return contractDTO;
    }
}
