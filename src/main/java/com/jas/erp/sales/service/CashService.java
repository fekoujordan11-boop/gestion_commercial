package com.jas.erp.sales.service;

import com.jas.erp.sales.DTO.CashDTO;
import com.jas.erp.sales.model.Cash;

import java.util.Optional;

public interface CashService {
    Cash createCash(CashDTO cashDTO) throws Exception;
    Optional<Cash> getCash(Long cash_id);
}
