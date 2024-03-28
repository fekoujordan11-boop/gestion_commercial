package com.jas.erp.base.response;

import com.jas.erp.license.models.License;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BaseCompleteResponse {
//Response
    private BaseCompanyResponse baseCompanyResponse;
    private License license;
    private Object user;

}
