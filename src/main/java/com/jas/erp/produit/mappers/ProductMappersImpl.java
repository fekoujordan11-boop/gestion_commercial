package com.jas.erp.produit.mappers;

import com.jas.erp.produit.DTOS.ProductDTO;
import com.jas.erp.produit.responses.ProductResponse;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;
//TODO add mappers
@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2024-02-13T09:26:05+1400",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.5 (Amazon.com Inc.)"
)
@Component
public class ProductMappersImpl implements ProductMappers {

    @Override
    public ProductResponse mapToDTO(ProductDTO productDTO) {
        if ( productDTO == null ) {
            return null;
        }

        ProductResponse productResponse = new ProductResponse();

        productResponse.setPro_id( productDTO.getPro_id() );
        productResponse.setDescription( productDTO.getDescription() );
        productResponse.setDesignation( productDTO.getDesignation() );
        productResponse.setCurrentQuantity( productDTO.getCurrentQuantity() );
        productResponse.setMark( productDTO.getMark() );
        productResponse.setPerishable( productDTO.isPerishable() );
        productResponse.setState( productDTO.getState() );
        productResponse.setMinimumThreshold( productDTO.getMinimumThreshold() );
        productResponse.setUnitPrice( productDTO.getUnitPrice() );
        productResponse.setReference( productDTO.getReference() );
        productResponse.setLevel( productDTO.getLevel() );
        productResponse.setUnit( productDTO.getUnit() );
        productResponse.setMedia( productDTO.getMedia() );

        return productResponse;
    }
}
