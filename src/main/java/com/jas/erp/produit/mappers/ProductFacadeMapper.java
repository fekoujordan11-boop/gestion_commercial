package com.jas.erp.produit.mappers;

import com.jas.erp.produit.Models.FileData;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Response.FileDataResponse;
import com.jas.erp.produit.facade.ProductFacade;
import org.springframework.stereotype.Component;

import java.util.Set;
import java.util.stream.Collectors;

@Component
public class ProductFacadeMapper {

    public ProductFacade toFacade(Product product) {
        return fromProduct(product);
    }

    public ProductFacade fromProduct(Product product) {
        if (product == null) {
            return null;
        }
        return new ProductFacade(
                product.getPro_id(),
                product.getStock_minimum(),
                product.getDescription(),
                product.getDesignation(),
                product.getCurrentQuantity(),
                product.getUnitPrice(),
                product.getPurchasePrice(),
                product.getWholeSalePrice(),
                product.getSellingPrice(),
                mapFileDataSetToResponseSet(product.getMediaList()),
                product.getCategory(),
                product.getProductStatus(),
                product.getUnit()
        );
    }

    private Set<FileDataResponse> mapFileDataSetToResponseSet(Set<FileData> fileDataSet) {
        if (fileDataSet == null) {
            return null;
        }
        return fileDataSet.stream()
                .map(media -> new FileDataResponse(media.getFile_id(), media.getName(), media.getFilePath()))
                .collect(Collectors.toSet());
    }
}
