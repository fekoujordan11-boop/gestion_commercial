package com.gestion_commerciale.gestion_produit.DTOS;

import lombok.Data;

@Data
public class QRcodeDTO {

    private long code;
    private Byte[] code_url;
    private Long product;
}
