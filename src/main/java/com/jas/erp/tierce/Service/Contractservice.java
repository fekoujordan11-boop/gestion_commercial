package com.jas.erp.tierce.Service;


import com.jas.erp.tierce.DTO.ContractDTO;
import com.jas.erp.tierce.model.Contract;

public interface Contractservice {

    Contract create(ContractDTO contractDTO,long emId);
    Contract update(ContractDTO contractDTO, long id,long emId);
    void delete(long id);

}
