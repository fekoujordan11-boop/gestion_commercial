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
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class ProductMapperImpl implements ProductMappers {

    @Autowired
    private CategoryMapper categoryMapper;

    @Override
    public Product toEntity(ProductDTO productDTO, Category category) {
        Product product = new Product();
        product.setDescription(productDTO.getDescription());
        product.setDesignation(productDTO.getDesignation());
        product.setUnitPrice(productDTO.getUnitPrice());
        product.setPurchasePrice(productDTO.getPurchasePrice());
        product.setSellingPrice(productDTO.getSellingPrice());
        product.setWholeSalePrice(productDTO.getWholeSalePrice());
        product.setCurrentQuantity(productDTO.getCurrentQuantity());
        product.setCategory(category);
        return product;
    }

    @Override
    public Product toFacade(ProductFacadeDTO productFacadeDTO, Category category) {
        Product product = new Product();
        product.setDescription(productFacadeDTO.getDescription());
        product.setStock_minimum(productFacadeDTO.getStock_minimum());
        product.setDesignation(productFacadeDTO.getDesignation());
        product.setProductStatus(productFacadeDTO.getProductStatus());
        product.setUnitPrice(productFacadeDTO.getUnitPrice());
        product.setPurchasePrice(productFacadeDTO.getPurchasePrice());
        product.setSellingPrice(productFacadeDTO.getSellingPrice());
        product.setWholeSalePrice(productFacadeDTO.getWholeSalePrice());
        product.setCurrentQuantity(productFacadeDTO.getCurrentQuantity());
        product.setCategory(category);
        return product;
    }

    @Override
    public ProductFacadeUpdate toUpdateFacade(ProductFacadeDTO productFacadeDTO, Category category,Unit unit) {
        ProductFacadeUpdate response = new ProductFacadeUpdate();
        response.setPro_id(productFacadeDTO.getPro_id());
        response.setStock_minimum(productFacadeDTO.getStock_minimum());
        response.setSellingPrice(productFacadeDTO.getSellingPrice());
        response.setProductStatus(productFacadeDTO.getProductStatus());
        response.setDesignation(productFacadeDTO.getDesignation());
        response.setCurrentQuantity(productFacadeDTO.getCurrentQuantity());
        response.setPurchasePrice(productFacadeDTO.getPurchasePrice());
        response.setUnitPrice(productFacadeDTO.getUnitPrice());
        response.setWholeSalePrice(productFacadeDTO.getWholeSalePrice());
        response.setDescription(productFacadeDTO.getDescription());
        response.setCategory(category);
        response.setUnit(unit);
        return response;
    }

    @Override
    public ProductUpdateResponse toUpdateResponse(ProductDTO productDTO, Category category,Unit unit) {
        ProductUpdateResponse response = new ProductUpdateResponse();
        response.setPro_id(productDTO.getPro_id());
        response.setSellingPrice(productDTO.getSellingPrice());
        response.setDesignation(productDTO.getDesignation());
        response.setCurrentQuantity(productDTO.getCurrentQuantity());
        response.setPurchasePrice(productDTO.getPurchasePrice());
        response.setUnitPrice(productDTO.getUnitPrice());
        response.setWholeSalePrice(productDTO.getWholeSalePrice());
        response.setDescription(productDTO.getDescription());
        response.setCategory(category);
        response.setUnit(unit);
        return response;
    }

    @Override
    public ProductResponse toResponse(Product product, Set<FileDataResponse> mediaResponses) {
        ProductResponse response = new ProductResponse();
        response.setPro_id(product.getPro_id());
        response.setCategory(product.getCategory());
        response.setDescription(product.getDescription());
        response.setDesignation(product.getDesignation());
        response.setCurrentQuantity(product.getCurrentQuantity());
        response.setPurchasePrice(product.getPurchasePrice());
        response.setSellingPrice(product.getSellingPrice());
        response.setWholeSalePrice(product.getWholeSalePrice());
        response.setUnitPrice(product.getUnitPrice());
        response.setMediaList(mediaResponses);
        return response;
    }

    @Override
    public Product toEntity(ProductDTO productDTO) {
        return null;
    }

    @Override
    public ProductResponse mapToResponse(Product product) {
        ProductResponse response = new ProductResponse();
        response.setPro_id(product.getPro_id());
        response.setCategory(product.getCategory());
        response.setUnit(product.getUnit());
        response.setDescription(product.getDescription());
        response.setDesignation(product.getDesignation());
        response.setCurrentQuantity(product.getCurrentQuantity());
        response.setPurchasePrice(product.getPurchasePrice());
        response.setSellingPrice(product.getSellingPrice());
        response.setWholeSalePrice(product.getWholeSalePrice());
        response.setUnitPrice(product.getUnitPrice());
        if (product.getMediaList() != null) {
            response.getMediaList().addAll(product.getMediaList().stream()
                    .map(media -> new FileDataResponse(media.getFile_id(), media.getName(), media.getFilePath()))
                    .collect(Collectors.toSet()));
        }
        return response;
    }

    @Override
    public ProductFacade mapToFacade(Product product) {
        ProductFacade response = new ProductFacade();
        response.setPro_id(product.getPro_id());
        response.setStock_minimum(product.getStock_minimum());
        response.setCategory(product.getCategory());
        response.setUnit(product.getUnit());
        response.setProductStatus(product.getProductStatus());
        response.setDescription(product.getDescription());
        response.setDesignation(product.getDesignation());
        response.setCurrentQuantity(product.getCurrentQuantity());
        response.setPurchasePrice(product.getPurchasePrice());
        response.setSellingPrice(product.getSellingPrice());
        response.setWholeSalePrice(product.getWholeSalePrice());
        response.setUnitPrice(product.getUnitPrice());
        return response;
    }


    @Override
    public ProductResponse mapToGetById(Product product) {
        ProductResponse response = new ProductResponse();
        response.setPro_id(product.getPro_id());
        response.setCategory(product.getCategory());
        response.setUnit(product.getUnit());
        response.setDescription(product.getDescription());
        response.setDesignation(product.getDesignation());
        response.setCurrentQuantity(product.getCurrentQuantity());
        response.setPurchasePrice(product.getPurchasePrice());
        response.setSellingPrice(product.getSellingPrice());
        response.setWholeSalePrice(product.getWholeSalePrice());
        response.setUnitPrice(product.getUnitPrice());
        if (product.getMediaList() != null) {
            response.getMediaList().addAll(product.getMediaList().stream()
                    .map(media -> new FileDataResponse(media.getFile_id(), media.getName(), media.getFilePath()))
                    .collect(Collectors.toSet()));
        }
        return response;
    }


    public ProductFacade mapToFacadeGetById(Product product) {
        ProductFacade response = new ProductFacade();
        response.setPro_id(product.getPro_id());
        response.setStock_minimum(product.getStock_minimum());
        response.setCategory(product.getCategory());
        response.setUnit(product.getUnit());
        response.setProductStatus(product.getProductStatus());
        response.setDescription(product.getDescription());
        response.setDesignation(product.getDesignation());
        response.setCurrentQuantity(product.getCurrentQuantity());
        response.setPurchasePrice(product.getPurchasePrice());
        response.setSellingPrice(product.getSellingPrice());
        response.setWholeSalePrice(product.getWholeSalePrice());
        response.setUnitPrice(product.getUnitPrice());
        if (product.getMediaList() != null) {
            response.getMediaList().addAll(product.getMediaList().stream()
                    .map(media -> new FileDataResponse(media.getFile_id(), media.getName(), media.getFilePath()))
                    .collect(Collectors.toSet()));
        }
        return response;
    }


}
