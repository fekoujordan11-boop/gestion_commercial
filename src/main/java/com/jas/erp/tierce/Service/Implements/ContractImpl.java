package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.tierce.DTO.ContractDTO;
import com.jas.erp.tierce.Repository.ContractRepo;
import com.jas.erp.tierce.Repository.EmployeeRepo;
import com.jas.erp.tierce.Service.Contractservice;
import com.jas.erp.tierce.model.Contract;
import com.jas.erp.tierce.model.Employee;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class ContractImpl implements Contractservice {
    private final ContractRepo contractRepo;
    private final EmployeeRepo employeeRepo;

    @Override
    public Contract create(ContractDTO contractDTO, long emId) {
        Contract con = new Contract();
        con.setAmount(contractDTO.getAmount());
        con.setStartDate(contractDTO.getStartDate());
        con.setEndDate(contractDTO.getEndDate());
        con.setReference(generateContractRef());
        con.setContractType(contractDTO.getContractType());
        Employee employee = employeeRepo.findById(emId).orElseThrow(EntityNotFoundException::new);
        con.setEmployee_id(employee);
        return contractRepo.save(con);
    }

    @Override
    public Contract update(ContractDTO contractDTO, long id,long emId) {
        Contract con = contractRepo.findById(id).orElseThrow(EntityNotFoundException::new);
        con.setAmount(contractDTO.getAmount());
        con.setStartDate(contractDTO.getStartDate());
        con.setEndDate(contractDTO.getEndDate());
        con.setReference(generateContractRef());
        Employee employee = employeeRepo.findById(emId).orElseThrow(EntityNotFoundException::new);
        con.setEmployee_id(employee);
        return contractRepo.save(con);
    }

    @Override
    public void delete(long id) {contractRepo.deleteById(id);}

    @Override
    public Optional<Contract> contractById(long id) {return contractRepo.findById(id);}

    @Override
    public List<Contract> listConctract() {return contractRepo.findAll();}

    private String generateContractRef() {
        long lastId;
        if (contractRepo.lastId() == null) {
            lastId = 1;
        } else {
            lastId = contractRepo.lastId() +1;
        }
        String reference = String.format("%05d", lastId);
        return "CON-"+ new SimpleDateFormat("yyyyMMdd").format(new Date())+"-"+reference;
    }
}
