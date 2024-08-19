package com.jas.erp.produit.mappers;

import com.jas.erp.produit.DTOS.ProductDTO;
import com.jas.erp.produit.DTOS.ProductFacadeDTO;
import com.jas.erp.produit.DTOS.ProductFacadeUpdate;
import com.jas.erp.produit.Models.Category;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Models.Unit;
import com.jas.erp.produit.Response.FileDataResponse;
import com.jas.erp.produit.Response.ProductResponse;
import com.jas.erp.produit.Response.ProductUpdateResponse;
import com.jas.erp.produit.facade.ProductFacade;


import java.util.Set;


public interface ProductMappers {

    Product toEntity(ProductDTO productDTO, Category category);
    ProductUpdateResponse toUpdateResponse(ProductDTO productDTO, Category category,Unit unit);
    ProductResponse toResponse(Product product, Set<FileDataResponse> mediaResponses);
    Product toEntity(ProductDTO productDTO);
    Product toFacade(ProductFacadeDTO productFacadeDTO, Category category);
    ProductFacadeUpdate toUpdateFacade(ProductFacadeDTO productFacadeDTO, Category category, Unit unit);
    ProductResponse mapToResponse(Product product);
    ProductFacade mapToFacade(Product product);
    ProductResponse mapToGetById(Product product);
    ProductFacade mapToFacadeGetById(Product product);


}
