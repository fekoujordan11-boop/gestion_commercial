package com.jas.erp.inventory.Services.implement;

import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.inventory.DTO.StockRemovalDTO;
import com.jas.erp.inventory.Enums.StockMovementType;
import com.jas.erp.inventory.Mappers.StockRemovalMappers;
import com.jas.erp.inventory.Response.StockRemovalResponse;
import com.jas.erp.inventory.Response.StockRemovalUpdateResponse;
import com.jas.erp.inventory.Services.StockRemovalService;
import com.jas.erp.inventory.models.StockRemoval;
import com.jas.erp.inventory.models.StocksEntry;
import com.jas.erp.inventory.repositories.StockEntryRepo;
import com.jas.erp.inventory.repositories.StockRemovalRepo;
import com.jas.erp.magasin.Entity.Magasin;
import com.jas.erp.magasin.Repository.MagasinRepository;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Repositories.ProductRepo;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;
import javax.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Transactional
public class StockRemovalImpl implements StockRemovalService {

    private final  StockRemovalRepo stockRemovalRepo;
    private final ProductRepo productRepo;
    private final MagasinRepository magRepo;
    private final StockEntryRepo stockEntryRepo;

    private final StockRemovalMappers stockRemovalMappers;

    @Override
    public StockRemovalResponse addSort(@Valid StockRemovalDTO stockRemovalDTO, int magId, long prodId) {

        StockRemoval str = new StockRemoval();
        Magasin mag = findMagasinById(magId);
        str.setMagasin(mag);
        Product prod = findProductById(prodId);
        str.setProducts(prod);
        str.setOutputDate(stockRemovalDTO.getOutputDate());
        str.setBs_ask_quantity(stockRemovalDTO.getBs_ask_quantity());
        str.setUnitOutPut(prod.getSellingPrice());
        str.setPriceOutput(outProduct(str));
        str.setMovementType(stockRemovalDTO.getMovementType());
        newQuantity(prod,stockRemovalDTO);
        stockRemovalRepo.save(str);

        return stockRemovalMappers.mapToEntity(str);
    }

    @Override
    public StockRemovalUpdateResponse updateSorti(@Valid StockRemovalDTO stockRemovalDTO, long srtId, int magId, long prodId) {
        StockRemoval str = findStockRemovalById(srtId);
        Magasin mag = findMagasinById(magId);
        str.setMagasin(mag);
        Product prod = findProductById(prodId);
        str.setProducts(prod);
        str.setOutputDate(stockRemovalDTO.getOutputDate());
        double qte = str.getBs_ask_quantity();
        str.setBs_ask_quantity(stockRemovalDTO.getBs_ask_quantity());
        str.setUnitOutPut(prod.getUnitPrice());
        str.setPriceOutput(str.getBs_ask_quantity() * str.getUnitOutPut());
        str.setMovementType(stockRemovalDTO.getMovementType());
        updateQuantityProduct(prod,qte,stockRemovalDTO);
        stockRemovalRepo.save(str);
        return stockRemovalMappers.mapToUpdate(str,mag,prod);
    }


    @Override
    public StockRemovalResponse getById(long id) {
        StockRemoval stockRemoval = findStockRemovalById(id);
        return stockRemovalMappers.mapTogetByid(stockRemoval);
    }

    @Override
    public List<StockRemovalResponse> getAll() {
        List<StockRemoval> stockRemoval = stockRemovalRepo.findAll(Sort.by(Sort.Direction.DESC, "outputDate"));
        return stockRemoval.stream().map(stockRemovalMappers::mapToEntity).collect(Collectors.toList());
    }

    @Override
    public List<StockRemovalResponse> getAllByProduct(long id) {
        Product product = findProductById(id);
        List<StockRemoval> stockRemoval = stockRemovalRepo.stocksRemovalList(product);
        return stockRemoval.stream().map(stockRemovalMappers::mapToEntity).collect(Collectors.toList());
    }

    @Override
    public void delete(long strId, long prodId) {
        StockRemoval stockRemoval = findStockRemovalById(strId);
        Product product = findProductById(prodId);
        addProductAfterDelete(product,stockRemoval);
        stockRemovalRepo.delete(stockRemoval);
    }

    private void addProductAfterDelete(Product product, StockRemoval stockRemoval){
        double addQuantity = product.getCurrentQuantity() + stockRemoval.getBs_ask_quantity();
        product.setCurrentQuantity(addQuantity);
        productRepo.save(product);
    }

    private void updateQuantityProduct(Product product, double quantity, @Valid StockRemovalDTO stockRemovalDTO){
        double addProduct = product.getCurrentQuantity() + quantity;
        double updateQuantityProduct = addProduct - stockRemovalDTO.getBs_ask_quantity();
        product.setCurrentQuantity(updateQuantityProduct);
        productRepo.save(product);
    }

   private double outProduct(StockRemoval stockRemoval){
        double priceOut = stockRemoval.getBs_ask_quantity() * stockRemoval.getUnitOutPut();
        return priceOut;
    }

    private void newQuantity(Product product, @Valid StockRemovalDTO stockRemovalDTO){
        double currentQuantity = product.getCurrentQuantity() - stockRemovalDTO.getBs_ask_quantity();
        product.setCurrentQuantity(currentQuantity);
        productRepo.save(product);
    }

    private Product findProductById(Long prodId){return productRepo.findById(prodId).orElseThrow(() -> new ApiRequestException("product not found"));}
    private StockRemoval findStockRemovalById(Long strId){return stockRemovalRepo.findById(strId).orElseThrow(() -> new ApiRequestException("stock not found"));}
    private Magasin findMagasinById(int magId){return magRepo.findById(magId).orElseThrow(() -> new ApiRequestException("magasin not found"));}



    @Override
    public void transfer(StockRemovalDTO stockRemovalDTO, int magOut, int magIn, long prodId) {
        Magasin mag1 = magRepo.findById(magOut).orElseThrow(EntityNotFoundException::new);
        Magasin mag2 = magRepo.findById(magIn).orElseThrow(EntityNotFoundException::new);
        Product prod = productRepo.findById(prodId).orElseThrow(EntityNotFoundException::new);
        StockRemoval str = new StockRemoval();
        str.setMovementType(StockMovementType.TRANSFER_DEPOT);
        str.setMagasin(mag1);
        str.setProducts(prod);
        str.setBs_ask_quantity(stockRemovalDTO.getBs_ask_quantity());
        double steIn = prod.getCurrentQuantity() - stockRemovalDTO.getBs_ask_quantity();
        prod.setCurrentQuantity(steIn);
        stockRemovalRepo.save(str);
        StocksEntry st = new StocksEntry();
        st.setSn_EntryQuantity(stockRemovalDTO.getBs_ask_quantity());
        st.setProducts(prod);
        stockEntryRepo.save(st);
    }
}
