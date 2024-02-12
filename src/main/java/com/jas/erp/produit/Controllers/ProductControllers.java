package com.jas.erp.produit.Controllers;


import com.jas.erp.produit.DTOS.ProductDTO;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Repositories.ProductRepo;
import com.jas.erp.produit.Services.ProductService;
import com.jas.erp.produit.Specification.ProductSpecifications;
import com.jas.erp.produit.responses.ProductResponse;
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

//TODO add response

@Slf4j
@RestController
@RequestMapping("/kyria")
public class ProductControllers {
    private final ProductService productService;
    private final ProductRepo productRepo;

    public ProductControllers(ProductService productService, ProductRepo productRepo) {
        this.productService = productService;
        this.productRepo = productRepo;
    }

    @PostMapping(value={"/product/create"},consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public ProductResponse createProd(@RequestPart ProductDTO productDTO, @RequestPart MultipartFile file, int width, int height) throws IOException {
        log.info("creating product..........");
        return productService.createProd(productDTO,file,width,height);
        }


   @PostMapping("/product/update")
    public ResponseEntity<Product> UpdateProd(@RequestBody ProductDTO productDTO){
        log.info("updating product..........");
        return new ResponseEntity<>(productService.Update(productDTO), HttpStatus.CREATED);
    }

    @GetMapping("/product/getPro/{prod_id}")
    public Optional<Product>getProd(@PathVariable(name = "prod_id") Long prod_id){
        return productService.getProd(prod_id);
    }

    @GetMapping("/product/All_prod")
    public List<Product> AllProd(){
        log.info("getting all prod.....");
        return productService.Allproduct();
    }

    @PostMapping("/product/delete/{prod_id}")
    public void deleteProd(@PathVariable(name = "prod_id") Long prod_id){
        productService.deleteprod(prod_id);
    }

    @GetMapping("/product/count")
    public Long countProd(){
        return productService.countProBycat();
    }


   @GetMapping("/product/search")
   public ResponseEntity<List<Product>> newSearch(@RequestParam(value = "mark",required = false) String mark, @RequestParam(value = "designation",required = false) String designation,
                                                  @RequestParam(value = "reference",required = false) String reference){
        return new ResponseEntity<>(productService.Search(mark, designation, reference),HttpStatus.OK);
   }

    @GetMapping("/product/filter")
    public List<Product> Filter(@RequestParam(value = "mark",required = false) String mark, @RequestParam(value = "designation",required = false) String designation,
                                                   @RequestParam(value = "reference",required = false) String reference){
        Specification<Product> specification = ProductSpecifications.getSpec(mark, designation, reference);
        return productRepo.findAll(specification);
    }
}
