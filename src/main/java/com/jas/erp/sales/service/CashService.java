package com.jas.erp.sales.service;

import com.jas.erp.sales.DTO.CashDTO;
import com.jas.erp.sales.model.Cash;
import com.jas.erp.sales.model.Payment;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface CashService {

    Cash createCash(CashDTO cashDTO) throws Exception;
    Optional<Cash> getCash(Long cash_id);
    List<Payment> getCashPayment(Long cash_id, Date startDate, Date endDate);
    void closeCash(Long cash_id);
}
