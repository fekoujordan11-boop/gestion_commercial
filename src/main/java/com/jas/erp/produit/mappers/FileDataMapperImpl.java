package com.jas.erp.produit.mappers;

import com.jas.erp.produit.Models.FileData;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Response.FileDataResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class FileDataMapperImpl implements FileDataMapper{
    @Override
    public FileData toEntity(MultipartFile image, Product product, String filePath) {
        FileData media = new FileData();
        media.setName(image.getOriginalFilename());
        media.setFilePath(filePath);
        media.setProduct(product);
        return media;
    }

    @Override
    public FileDataResponse toResponse(FileData media) {
        return new FileDataResponse(media.getFile_id(), media.getName(), media.getFilePath());
    }
}
