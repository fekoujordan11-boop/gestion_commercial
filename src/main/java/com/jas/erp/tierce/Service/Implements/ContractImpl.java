package com.jas.erp.tierce.Service.Implements;

import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.tierce.DTO.ContractDTO;
import com.jas.erp.tierce.Mappers.ContractMappers;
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
    private final ContractMappers contractMappers;

    @Override
    public Contract create(ContractDTO contractDTO, long emId) {
        Employee employee = findEmployeeById(emId);
        Contract con = contractMappers.mapToDTO(contractDTO,employee);
        con.setReference(generateContractRef());
        return contractRepo.save(con);
    }

    @Override
    public Contract update(ContractDTO contractDTO, long id,long emId) {
        Employee employee = findEmployeeById(emId);
        Contract contract = findContractById(id);
        contractMappers.mapToEntity(contractDTO,contract,employee);
        return contractRepo.save(contract);
    }

    @Override
    public void delete(long id) {contractRepo.deleteById(id);}

    @Override
    public Optional<Contract> contractById(long id) {return contractRepo.findById(id);}

    @Override
    public List<Contract> listConctract() {return contractRepo.findAll();}

    private Employee findEmployeeById(long id){return employeeRepo.findById(id).orElseThrow(()-> new ApiRequestException("Employee not found"));}

    private Contract findContractById(long id){return contractRepo.findById(id).orElseThrow(()-> new ApiRequestException("Contract not found"));}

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
