package com.jas.erp.produit.Services;

import com.jas.erp.produit.DTOS.ProductDTO;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.responses.ProductResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
//TODO add responses

public interface ProductService {
    ProductResponse createProd(ProductDTO productDTO, MultipartFile file, int width, int height) throws IOException;
    Product Update(ProductDTO productDTO);
    Optional<Product> getProd(Long pro_id);
    List<Product>Allproduct();
    void deleteprod(Long pro_id);
    Long countProBycat();
   //List<Product> SearchBySearchContext(SearchContext searchContext);
    List<Product> Search(String mark, String designation, String reference);

}
