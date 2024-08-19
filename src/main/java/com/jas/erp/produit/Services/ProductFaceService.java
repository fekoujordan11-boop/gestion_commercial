package com.jas.erp.produit.Services;

import com.jas.erp.produit.DTOS.ProductFacadeDTO;
import com.jas.erp.produit.DTOS.ProductFacadeUpdate;
import com.jas.erp.produit.facade.ProductFacade;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ProductFaceService {

    ProductFacade createFacadeProduct(ProductFacadeDTO productFacadeDTO, MultipartFile[] images);
    ProductFacade getFacadeProductById(Long pro_id);
    List<ProductFacade> AllFacadeProducts();
    ProductFacadeUpdate UpdateFacadeProduct(ProductFacadeDTO productFacadeDTO, Long id);
    List<ProductFacade> getAllProductForSale();
    void deleteFacadeProduct(Long pro_id);
}
