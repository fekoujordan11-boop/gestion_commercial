package com.jas.erp.produit.Services.Impl;

import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.produit.DTOS.ProductDTO;
import com.jas.erp.produit.Models.Category;
import com.jas.erp.produit.Models.FileData;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Repositories.*;
import com.jas.erp.produit.Response.FileDataResponse;
import com.jas.erp.produit.Response.ProductResponse;
import com.jas.erp.produit.Response.ProductUpdateResponse;
import com.jas.erp.produit.Services.ProductService;
import com.jas.erp.produit.mappers.FileDataMapper;
import com.jas.erp.produit.mappers.ProductMappers;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;
//TODO add responses

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepo productRepo;
    private final FileDataRepository fileDataRepository;
    private final CategoryRepo categoryRepo;
    private final ProductMappers productMappers;
    private final FileDataMapper fileDataMapper;

    private final String mediaDirectory = "src/main/resources/static/medias/";

    @Override
    public ProductResponse createProd(ProductDTO productDTO, MultipartFile[] images) {
        Category category = categoryRepo.findById(productDTO.getCategory())
                .orElseThrow(() -> new ApiRequestException("category not found"));

        Product product = productMappers.toEntity(productDTO, category);
        productRepo.save(product);

        Set<FileData> mediaSet = new HashSet<>();
        if (images != null) {
            for (MultipartFile image : images) {
                if (!image.isEmpty()) {
                    String fileName = image.getOriginalFilename();
                    Path filePath = Paths.get(mediaDirectory, fileName);
                    try {
                        Files.createDirectories(filePath.getParent());
                        Files.write(filePath, image.getBytes());
                    } catch (IOException e) {
                        throw new RuntimeException("Failed to store file " + fileName, e);
                    }

                    FileData media = fileDataMapper.toEntity(image, product, "/static/medias/" + fileName);
                    fileDataRepository.save(media);
                    mediaSet.add(media);
                }
            }
        }
        product.setMediaList(mediaSet);
        productRepo.save(product);

        Set<FileDataResponse> mediaResponses = mediaSet.stream()
                .map(fileDataMapper::toResponse)
                .collect(Collectors.toSet());
        return productMappers.toResponse(product, mediaResponses);
    }


    @Override
    public ProductUpdateResponse UpdateProduct(ProductDTO productDTO, Long id) {
        Product product=productRepo.findById(id).orElseThrow(()-> new ApiRequestException("product not found"));
        Category category = categoryRepo.findById(productDTO.getCategory())
                .orElseThrow(() -> new ApiRequestException("category not found"));
        product.setDescription(productDTO.getDescription());
        product.setDesignation(productDTO.getDesignation());
        product.setUnitPrice(productDTO.getUnitPrice());
        product.setPurchasePrice(productDTO.getPurchasePrice());
        product.setSellingPrice(productDTO.getSellingPrice());
        product.setWholeSalePrice(productDTO.getWholeSalePrice());
        product.setCurrentQuantity(productDTO.getCurrentQuantity());
        product.setCategory(category);
        productRepo.save(product);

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
        return response;
    }

    @Override
    public ProductResponse getProductById(Long pro_id) {
        Product product = productRepo.findById(pro_id)
                .orElseThrow(() -> new ApiRequestException("Product not found"));
        return productMappers.mapToGetById(product);
    }

    @Override
    public List<ProductResponse> AllProducts() {
        List<Product> products =productRepo.findAll();
        return products.stream()
                .map(productMappers::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteProduct(Long pro_id) {
       productRepo.deleteById(pro_id);
    }

    @Override
    public Long countProByCat() {
        return productRepo.count();
    }

    @Override
    public List<Product> SearchProduct(String mark, String designation, String reference) {
        return productRepo.Search(mark, designation, reference);
    }


}
