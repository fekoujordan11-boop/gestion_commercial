package com.gestion_commerciale.gestion_produit.Services;

import com.gestion_commerciale.gestion_produit.DTOS.ProductDTO;
import com.gestion_commerciale.gestion_produit.Models.Product;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    Product createProd(ProductDTO productDTO, MultipartFile[] file);
    Product Update(ProductDTO productDTO);
    Optional<Product> getProd(Long pro_id);
    List<Product>Allproduct();
    void deleteprod(Long pro_id);
    Long countProBycat();
   //List<Product> SearchBySearchContext(SearchContext searchContext);
    List<Product> Search(String mark, String designation, String reference);

}
