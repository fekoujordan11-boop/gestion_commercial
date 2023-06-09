package com.jas.erp.produit.Services;

import com.jas.erp.produit.DTOS.ProductDTO;
import com.jas.erp.produit.Models.Product;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

/**
 *
 */
public interface ProductService {
    Product createProd(ProductDTO productDTO, MultipartFile[] file, int width, int height);
    Product Update(ProductDTO productDTO);
    Optional<Product> getProd(Long pro_id);
    List<Product> All_product();
    void delete_prod(Long pro_id);
    Long countProByCat();
    List<Product> Search(String mark, String designation, String reference);

}
