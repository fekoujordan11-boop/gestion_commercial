package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.ContractDTO;
import com.jas.erp.tierce.Repository.ContractRepo;
import com.jas.erp.tierce.Service.Contractservice;
import com.jas.erp.tierce.model.Contract;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;

@Service
@AllArgsConstructor
public class ContractImpl implements Contractservice {
    private final ContractRepo contractRepo;

    @Override
    public Contract create(ContractDTO contractDTO) {
        Contract con = new Contract();
        con.setAmount(contractDTO.getAmount());
        con.setEndDate(contractDTO.getEndDate());
        con.setReference(generateContractref());
        return contractRepo.save(con);
    }

    @Override
    public Contract update(ContractDTO contractDTO) {
        Contract con = new Contract();
        con.setId(contractDTO.getId());
        con.setAmount(contractDTO.getAmount());
        con.setEndDate(contractDTO.getEndDate());
        con.setReference(generateContractref());
        return contractRepo.save(con);
    }

    @Override
    public void delete(long id) {contractRepo.deleteById(id);}

    private String generateContractref() {
        int last = contractRepo.lastId() +1;
        String reference = String.format("%05d", last);
        return "CON-"+ new SimpleDateFormat("yyyyMMdd").format(new Date())+"-"+reference;
    }
}
