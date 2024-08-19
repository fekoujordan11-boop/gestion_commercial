package com.jas.erp.produit.Controllers;


import com.jas.erp.produit.DTOS.ProductDTO;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Repositories.ProductRepo;
import com.jas.erp.produit.Response.FileDataResponse;
import com.jas.erp.produit.Response.ProductResponse;
import com.jas.erp.produit.Response.ProductUpdateResponse;
import com.jas.erp.produit.Services.ProductService;
import com.jas.erp.produit.Specification.ProductSpecifications;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Set;

//TODO add response

@Slf4j
@RestController
@RequestMapping("/kyria")
public class  ProductControllers {
    private final ProductService productService;
    private final ProductRepo productRepo;

    public ProductControllers(ProductService productService, ProductRepo productRepo) {
        this.productService = productService;
        this.productRepo = productRepo;
    }

    @PostMapping(value={"/product/create"},consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public ProductResponse createProd(@RequestPart ProductDTO productDTO, @RequestPart(required = false) MultipartFile[] file) throws IOException {
        log.info("creating product..........");
        return productService.createProd(productDTO,file);
        }


   @PutMapping("/product/update/{id}")
    public ResponseEntity<ProductUpdateResponse> UpdateProd(@RequestBody ProductDTO productDTO, @PathVariable Long id){
        log.info("updating product..........");
        return new ResponseEntity<>(productService.UpdateProduct(productDTO,id), HttpStatus.CREATED);
    }

    @GetMapping("/product/getPro/{prod_id}")
    public ProductResponse getProd(@PathVariable(name = "prod_id") Long prod_id){
        return productService.getProductById(prod_id);
    }

    @GetMapping("/product/All_prod")
    public List<ProductResponse> AllProd(){
        log.info("getting all prod.....");
        return productService.AllProducts();
    }

    @PostMapping("/product/delete/{prod_id}")
    public void deleteProd(@PathVariable(name = "prod_id") Long prod_id){
        productService.deleteProduct(prod_id);
    }

    @GetMapping("/product/count")
    public Long countProd(){
        return productService.countProByCat();
    }


   @GetMapping("/product/search")
   public ResponseEntity<List<Product>> newSearch(@RequestParam(value = "mark",required = false) String mark, @RequestParam(value = "designation",required = false) String designation,
                                                  @RequestParam(value = "reference",required = false) String reference){
        return new ResponseEntity<>(productService.SearchProduct(mark, designation, reference),HttpStatus.OK);
   }

    @GetMapping("/product/filter")
    public List<Product> Filter(@RequestParam(value = "mark",required = false) String mark, @RequestParam(value = "designation",required = false) String designation,
                                                   @RequestParam(value = "reference",required = false) String reference){
        Specification<Product> specification = ProductSpecifications.getSpec(mark, designation, reference);
        return productRepo.findAll(specification);
    }
}
