package com.jas.erp.tierce.Service;


import com.jas.erp.tierce.DTO.ContractDTO;
import com.jas.erp.tierce.model.Contract;

public interface Contractservice {

    Contract create(ContractDTO contractDTO);
    Contract update(ContractDTO contractDTO);
    void delete(long id);

}
