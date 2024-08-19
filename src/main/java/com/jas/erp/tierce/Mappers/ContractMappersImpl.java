package com.jas.erp.tierce.Mappers;

import com.jas.erp.tierce.DTO.ContractDTO;
import com.jas.erp.tierce.model.Contract;
import com.jas.erp.tierce.model.Employee;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2024-08-15T14:33:38+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.8 (Amazon.com Inc.)"
)
@Component
public class ContractMappersImpl implements ContractMappers {

    @Override
    public Contract mapToDTO(ContractDTO contractDTO, Employee employee) {
        if ( contractDTO == null && employee == null ) {
            return null;
        }

        Contract contract = new Contract();

        if ( contractDTO != null ) {
            contract.setConId( contractDTO.getConId() );
            contract.setAmount( contractDTO.getAmount() );
            contract.setEndDate( contractDTO.getEndDate() );
            contract.setStartDate( contractDTO.getStartDate() );
            contract.setContractType( contractDTO.getContractType() );
        }
        contract.setEmployee( employee );

        return contract;
    }

    @Override
    public Contract mapToEntity(ContractDTO contractDTO, Contract contract, Employee employee) {
        if ( contractDTO == null && employee == null ) {
            return contract;
        }

        if ( contractDTO != null ) {
            contract.setAmount( contractDTO.getAmount() );
            contract.setEndDate( contractDTO.getEndDate() );
            contract.setStartDate( contractDTO.getStartDate() );
            contract.setContractType( contractDTO.getContractType() );
        }
        contract.setEmployee( employee );

        return contract;
    }
}
