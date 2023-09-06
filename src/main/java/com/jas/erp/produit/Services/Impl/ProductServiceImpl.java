package com.jas.erp.produit.Services.Impl;

import com.jas.erp.produit.DTOS.ProductDTO;
import com.jas.erp.produit.Models.Category;
import com.jas.erp.produit.Models.Iventory;
import com.jas.erp.produit.Models.Level;
import com.jas.erp.produit.Models.Media;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Models.Productline;
import com.jas.erp.produit.Models.Unit;
import com.jas.erp.produit.Repositories.CategoriesRepo;
import com.jas.erp.produit.Repositories.InventoryRepository;
import com.jas.erp.produit.Repositories.LevelRepo;
import com.jas.erp.produit.Repositories.ProductLineRepo;
import com.jas.erp.produit.Repositories.ProductRepo;
import com.jas.erp.produit.Repositories.UnitRepo;
import com.jas.erp.produit.Services.ProductService;
import com.jas.erp.produit.Services.QrService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.persistence.EntityNotFoundException;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepo productRepo;
    private final CategoriesRepo categoryRepo;
    private final UnitRepo unitRepo;
    private final StorageService storageService;
    private final LevelRepo levelRepo;
    private final ProductLineRepo productLineRepo;
    private final InventoryRepository inventoryRepository;
    private final QrService qrService;

    @Override
    public Product createProd(ProductDTO productDTO, MultipartFile file, int width, int height) throws IOException {
        Product product = new Product();
        product.setDescription(productDTO.getDescription());
        product.setDesignation(productDTO.getDesignation());
//        product.setCurrentQuantity(productDTO.getCurrentQuantity());
        product.setMinimumThreshold(productDTO.getMinimumThreshold());
        product.setPerishable(false);
        product.setState(productDTO.getState());
        product.setMark(productDTO.getMark());
        product.setReference(productDTO.getReference());
        product.setUnitPrice(productDTO.getUnitPrice());
        Productline productline=productLineRepo.findById(productDTO.getProductline()).orElseThrow(EntityNotFoundException::new);
        product.setProductLine(productline);
        Category category=categoryRepo.findById(productDTO.getCategorie()).orElseThrow(EntityNotFoundException::new);
        product.setCategory(category);
        Unit unit = unitRepo.findById(productDTO.getUnit()).orElseThrow(EntityNotFoundException::new);
        product.setUnit(unit);
        Level level = levelRepo.findById(productDTO.getLevel()).orElseThrow(EntityNotFoundException::new);
        product.setLevel(level);
        Iventory inv = inventoryRepository.findById(productDTO.getIventory()).orElseThrow(EntityNotFoundException::new);
        product.setIventory(inv);
        byte[] qrcode = qrService.generateQR(productDTO,width,height);
        product.setQrCode(qrcode);
        qrService.saveQrcode(productDTO,width,height);
        product.setMedia(storageService.uploadImage(file));
//        try{
//            Set<Media> img= uploadimg(file);
//            product.setMedia(img);
//           return productRepo.save(product);
//        }catch (Exception e){
//            System.out.println(e.getMessage());
//            return null;
//        }
        return product;
    }


    public Set<Media> uploadimg(MultipartFile[] multipartFiles) throws IOException {
        Set<Media> img = new HashSet<>();
        for(MultipartFile file: multipartFiles){
            Media imga = new Media(
                    file.getOriginalFilename(),
                    file.getContentType(),
                    file.getBytes()
            );
            img.add(imga);
        }
        return img;
    }
    @Override
    public Product Update(ProductDTO productDTO) {
        Product product=new Product();
        product.setPro_id(productDTO.getPro_id());
        product.setDescription(productDTO.getDescription());
        product.setDesignation(productDTO.getDesignation());
        product.setCurrentQuantity(productDTO.getCurrentQuantity());
        product.setMinimumThreshold(productDTO.getMinimumThreshold());
        product.setPerishable(false);
        product.setState(productDTO.getState());
        product.setMark(productDTO.getMark());
        product.setReference(productDTO.getReference());
        product.setUnitPrice(productDTO.getUnitPrice());
        if(productDTO.getCategorie() !=null){
            product.setCategory(categoryRepo.findById(productDTO.getCategorie()).orElseThrow(EntityNotFoundException::new));
        }
        if(productDTO.getUnit()!=null){
            product.setUnit(unitRepo.findById(productDTO.getUnit()).orElseThrow(EntityNotFoundException::new));
        }
        if(productDTO.getLevel()!=null){
            product.setLevel(levelRepo.findById(productDTO.getLevel()).orElseThrow(EntityNotFoundException::new));
        }
        if (productDTO.getIventory()!=null){
            product.setIventory(inventoryRepository.findById(productDTO.getIventory()).orElseThrow(EntityNotFoundException::new));
        }
        productRepo.save(product);
        return product;
    }

    @Override
    public Optional<Product> getProd(Long pro_id) {
        return productRepo.findById(pro_id);
    }

    @Override
    public List<Product> Allproduct() {
        return productRepo.findAll();
    }

    @Override
    public void deleteprod(Long pro_id) {
       productRepo.deleteById(pro_id);
    }

    @Override
    public Long countProBycat() {
        return productRepo.count();
    }


    @Override
    public List<Product> Search(String mark, String designation, String reference) {
        return productRepo.Search(mark, designation, reference);
    }


}
