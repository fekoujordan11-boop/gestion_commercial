package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.ContractDTO;
import com.jas.erp.tierce.Service.Contractservice;
import com.jas.erp.tierce.model.Contract;
import org.springframework.stereotype.Service;

@Service
public class ContractImpl implements Contractservice {

    @Override
    public Contract create(ContractDTO contractDTO) {
        return null;
    }

    @Override
    public Contract update(ContractDTO contractDTO) {
        return null;
    }

    @Override
    public void delete(long id) {

    }
}
