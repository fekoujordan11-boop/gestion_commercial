package com.jas.erp.produit.Controllers.facadeController;

import com.jas.erp.produit.DTOS.ProductFacadeDTO;
import com.jas.erp.produit.DTOS.ProductFacadeUpdate;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Repositories.ProductRepo;
import com.jas.erp.produit.Services.ProductFaceService;
import com.jas.erp.produit.Services.ProductService;
import com.jas.erp.produit.facade.ProductFacade;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/kyria")

public class ProductFacadeController {

    private final ProductFaceService productFaceService;
    private final ProductService productService;
    private final ProductRepo productRepo;

    public ProductFacadeController(ProductFaceService productFaceService, ProductService productService, ProductRepo productRepo) {
        this.productFaceService = productFaceService;
        this.productService = productService;
        this.productRepo = productRepo;
    }

    @PostMapping(value={"/product/facade/create"},consumes = {MediaType.MULTIPART_FORM_DATA_VALUE})
    public ProductFacade createFacadeProduct(@RequestPart ProductFacadeDTO productFacadeDTO, @RequestPart(required = false) MultipartFile[] file) throws IOException {
        log.info("creating product..........");
        return productFaceService.createFacadeProduct(productFacadeDTO,file);
    }

    @PutMapping("/product/facade/update/{id}")
    public ResponseEntity<ProductFacadeUpdate> UpdateProd(@RequestBody ProductFacadeDTO productFacadeDTO, @PathVariable Long id){
        log.info("updating product..........");
        return new ResponseEntity<>(productFaceService.UpdateFacadeProduct(productFacadeDTO,id), HttpStatus.CREATED);
    }

    @GetMapping("product/forSales")
    public List<ProductFacade> getAllForSale(){
        return productFaceService.getAllProductForSale();
    }

    @GetMapping("/product/facade/getPro/{prod_id}")
    public ProductFacade getProd(@PathVariable(name = "prod_id") Long prod_id){
        return productFaceService.getFacadeProductById(prod_id);
    }

    @GetMapping("/product/facade/All_prod")
    public List<ProductFacade> AllProd(){
        log.info("getting all prod.....");
        return productFaceService.AllFacadeProducts();
    }

    @DeleteMapping("/product/facade/delete/{prod_id}")
    public void deleteProd(@PathVariable(name = "prod_id") Long prod_id){
        productService.deleteProduct(prod_id);
    }


}
