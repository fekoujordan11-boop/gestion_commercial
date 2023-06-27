package com.jas.erp.sales.service;

import com.jas.erp.sales.DTO.BillPayDTO;
import com.jas.erp.sales.model.BillPay;

public interface BillPayService {

    BillPay addBillPay(BillPayDTO billPayDTO,Long inv_id,Long cash_id,Long pay_id);
}
