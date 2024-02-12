package com.jas.erp.produit.mappers;

import com.jas.erp.produit.DTOS.ProductDTO;
import com.jas.erp.produit.responses.ProductResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMappers {

    ProductResponse mapToDTO(ProductDTO productDTO);
}
