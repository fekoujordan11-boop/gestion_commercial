package com.jas.erp.tierce.DTO;

import com.jas.erp.tierce.Enums.Status;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel
public class PersonDTO {

    private long id;
    @ApiModelProperty(required = true)
    private String  bankAccountNumber;
    @ApiModelProperty(required = true)
    private String bankName ;
    private String description;
    @ApiModelProperty(required = true)
    private String gender;
    @ApiModelProperty(required = true)
    private Date id_cardDeliveranceDate;
    @ApiModelProperty(required = true)
    private String idCardDumber;
    private Date creation_date;
    private Date last_update;
    @ApiModelProperty(required = true)
    private String name;
    @ApiModelProperty(required = true)
    private String prenoms;
    @ApiModelProperty(required = true)
    private Status status;

}
