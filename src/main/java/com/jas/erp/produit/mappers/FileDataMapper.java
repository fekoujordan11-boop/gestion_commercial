package com.jas.erp.produit.mappers;

import com.jas.erp.produit.Models.FileData;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Response.FileDataResponse;
import org.springframework.web.multipart.MultipartFile;

public interface FileDataMapper {
    FileData toEntity(MultipartFile image, Product product, String filePath);
    FileDataResponse toResponse(FileData media);
}
