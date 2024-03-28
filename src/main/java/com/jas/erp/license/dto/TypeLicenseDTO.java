package com.jas.erp.license.dto;



import com.jas.erp.license.enums.Plateform;
import com.jas.erp.license.enums.Unite;
import lombok.Data;

@Data
public class TypeLicenseDTO {
    //
    private Unite unite;
    private Plateform plateform;
    private String label;
    private long price;
    private int account_nbr;
}
