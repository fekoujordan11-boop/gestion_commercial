package com.jas.erp.produit.Services.Impl;

import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.produit.DTOS.ProductFacadeDTO;
import com.jas.erp.produit.DTOS.ProductFacadeUpdate;
import com.jas.erp.produit.Models.Category;
import com.jas.erp.produit.Models.FileData;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Models.Unit;
import com.jas.erp.produit.Repositories.CategoryRepo;
import com.jas.erp.produit.Repositories.FileDataRepository;
import com.jas.erp.produit.Repositories.ProductRepo;
import com.jas.erp.produit.Repositories.UnitRepo;
import com.jas.erp.produit.Services.ProductFaceService;
import com.jas.erp.produit.facade.ProductFacade;
import com.jas.erp.produit.mappers.FileDataMapper;
import com.jas.erp.produit.mappers.ProductFacadeMapper;
import com.jas.erp.produit.mappers.ProductMappers;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductFacadeServiceImpl implements ProductFaceService {

    private final ProductRepo productRepo;
    private final FileDataRepository fileDataRepository;
    private final CategoryRepo categoryRepo;
    private final UnitRepo unitRepo;
    private final ProductFacadeMapper productFacadeMapper;
    private final ProductMappers productMappers;
    private final FileDataMapper fileDataMapper;

    private final String mediaDirectory = "src/main/resources/static/medias/";
    @Override
    public ProductFacade createFacadeProduct(ProductFacadeDTO productFacadeDTO, MultipartFile[] images) {
        Category category = categoryRepo.findById(productFacadeDTO.getCategory())
                .orElseThrow(() -> new ApiRequestException("category not found"));
//        Unit unit = unitRepo.findById(productFacadeDTO.getUnit())
//                .orElseThrow(()-> new ApiRequestException("unit not found"));

        Product product = productMappers.toFacade(productFacadeDTO, category);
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

                    FileData media = fileDataMapper.toEntity(image, product, "/static/Medias/" + fileName);
                    fileDataRepository.save(media);
                    mediaSet.add(media);
                }
            }
        }
        product.setMediaList(mediaSet);
        productRepo.save(product);

        return productFacadeMapper.toFacade(product);
    }

    @Override
    public ProductFacadeUpdate UpdateFacadeProduct(ProductFacadeDTO productFacadeDTO, Long id) {

        Product product = productRepo.findById(id)
                .orElseThrow(() -> new ApiRequestException("Product not found"));

        Category category = categoryRepo.findById(productFacadeDTO.getCategory())
                .orElseThrow(() -> new ApiRequestException("Category not found"));

        Unit unit = unitRepo.findById(productFacadeDTO.getUnit())
                .orElseThrow(()-> new ApiRequestException("unit not found"));

        product.setDescription(productFacadeDTO.getDescription());
        product.setDesignation(productFacadeDTO.getDesignation());
        product.setUnitPrice(productFacadeDTO.getUnitPrice());
        product.setPurchasePrice(productFacadeDTO.getPurchasePrice());
        product.setSellingPrice(productFacadeDTO.getSellingPrice());
        product.setWholeSalePrice(productFacadeDTO.getWholeSalePrice());
        product.setCurrentQuantity(productFacadeDTO.getCurrentQuantity());
        product.setCategory(category);
        product.setUnit(unit);
        productRepo.save(product);

        return productMappers.toUpdateFacade(productFacadeDTO,category,unit);
    }

    @Override
    public List<ProductFacade> getAllProductForSale() {
        List<Product> products =productRepo.findAllForSale();
        return products.stream()
                .map(productMappers::mapToFacadeGetById)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteFacadeProduct(Long pro_id) {
        productRepo.deleteById(pro_id);
    }

    @Override
    public ProductFacade getFacadeProductById(Long pro_id) {
        Product product = productRepo.findById(pro_id)
                .orElseThrow(() -> new ApiRequestException("Product not found"));
        return productMappers.mapToFacadeGetById(product);
    }

    @Override
    public List<ProductFacade> AllFacadeProducts() {
        List<Product> products =productRepo.findAll();
        return products.stream()
                .map(productMappers::mapToFacade)
                .collect(Collectors.toList());
    }

}
