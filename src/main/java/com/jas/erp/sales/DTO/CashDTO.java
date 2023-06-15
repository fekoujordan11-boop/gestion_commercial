package com.jas.erp.sales.DTO;

import com.jas.erp.sales.Enums.CaisseStatus;
import com.jas.erp.sales.model.Payment;
import lombok.Data;
import java.util.Date;
import java.util.List;
import java.util.UUID;


@Data
public class CashDTO {

    private Long cash_id;
    private double cashBalance;
    private UUID cashCode;
    private Date closeCash;
    private Date openCash;
    private double CSH_entries;
    private CaisseStatus status;
    private double CSH_outflows;


}
