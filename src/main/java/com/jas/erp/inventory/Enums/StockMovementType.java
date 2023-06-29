package com.jas.erp.inventory.Enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum StockMovementType {

    NORMAL_ENTRY,TRANSFER_DEPOT,EXIT_CONSUMPTION,NORMAL_OUTPUT
}
