package com.jas.erp.produit.Services;

import com.jas.erp.produit.DTOS.ProductDTO;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Response.ProductResponse;
import com.jas.erp.produit.Response.ProductUpdateResponse;
import com.jas.erp.produit.facade.ProductFacade;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
//TODO add responses

public interface ProductService {
    ProductResponse createProd(ProductDTO productDTO, MultipartFile[] images) throws IOException;
    ProductUpdateResponse UpdateProduct(ProductDTO productDTO, Long id);
    ProductResponse getProductById(Long pro_id);
    List<ProductResponse> AllProducts();
    void deleteProduct(Long pro_id);
    Long countProByCat();
    List<Product> SearchProduct(String mark, String designation, String reference);

}
