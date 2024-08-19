package com.jas.erp.inventory.Services.implement;

import com.jas.erp.exceptions.ApiRequestException;
import com.jas.erp.inventory.DTO.StocksEntryDTO;

import com.jas.erp.inventory.Mappers.StockEntryMappers;
import com.jas.erp.inventory.Response.StockEntryResponse;
import com.jas.erp.inventory.Response.StockEntryUpdateResponse;
import com.jas.erp.inventory.Services.StocksEntryService;
import com.jas.erp.inventory.models.StocksEntry;
import com.jas.erp.inventory.repositories.StockEntryRepo;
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
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Transactional
public class StocksEntryImpl implements StocksEntryService {

    private final StockEntryRepo stockEntryRepo;
    private final ProductRepo productRepo;
    private final MagasinRepository magasinRepo;
    private final StockEntryMappers stockEntryMappers;

    @Override
    public StockEntryResponse addStock(@Valid StocksEntryDTO stocksEntryDTO, int magId, long prodId) {

        StocksEntry ste = new StocksEntry();
        Product prod = findProductById(prodId);
        ste.setProducts(prod);
        Magasin magasin = findMagasinById(magId);
        ste.setMagasin(magasin);
        ste.setEntryDate(stocksEntryDTO.getEntryDate());
        ste.setSn_EntryQuantity(stocksEntryDTO.getSn_EntryQuantity());
        quantity(prod,ste);
        ste.setTotalAmount(ste.getSn_EntryQuantity() * prod.getPurchasePrice());
        ste.setType(stocksEntryDTO.getType());
        stockEntryRepo.save(ste);

        return stockEntryMappers.mapTOEntity(ste);
    }

    private void quantity(Product product, StocksEntry stocksEntry){
        double curentQuantity = product.getCurrentQuantity() + stocksEntry.getSn_EntryQuantity();
        product.setCurrentQuantity(curentQuantity);
        productRepo.save(product);
    }




    @Override
    public StockEntryResponse getById(long id) {
        StocksEntry stocksEntry = findStockEntryById(id);
            return stockEntryMappers.mapToGetbyId(stocksEntry);
    }

    @Override
    public List<StockEntryResponse> getProdByStock(long id) {
        Product product = findProductById(id);
        List<StocksEntry> stocksEntryList = stockEntryRepo.findProdByStock(product);
        return stocksEntryList.stream().map(stockEntryMappers::mapTOEntity).collect(Collectors.toList());
    }

    @Override
    public List<StockEntryResponse> AllStockEntry() {
        List<StocksEntry> stocksEntry = stockEntryRepo.findAll(Sort.by(Sort.Direction.DESC, "entryDate"));
        return stocksEntry.stream().map(stockEntryMappers::mapTOEntity).collect(Collectors.toList());
    }

    @Override
    public StockEntryUpdateResponse updateStock(@Valid StocksEntryDTO stocksEntryDTO, long steId, int magId, long proId) {
        StocksEntry ste = findStockEntryById(steId);
        Product prod = findProductById(proId);
        ste.setProducts(prod);
        Magasin magasin = findMagasinById(magId);
        ste.setMagasin(magasin);
        double qte = ste.getSn_EntryQuantity();
        ste.setEntryDate(stocksEntryDTO.getEntryDate());
        ste.setSn_EntryQuantity(stocksEntryDTO.getSn_EntryQuantity());
        quantityUpdate(prod,qte,stocksEntryDTO);
        ste.setTotalAmount(ste.getSn_EntryQuantity() * prod.getPurchasePrice());
        ste.setType(stocksEntryDTO.getType());
        stockEntryRepo.save(ste);
        return stockEntryMappers.mapToUpdate(ste,magasin,prod);
    }

    private void quantityUpdate(Product product, double quantity, @Valid StocksEntryDTO stocksEntryDTO){
        double newQuantity = (product.getCurrentQuantity() - quantity) + stocksEntryDTO.getSn_EntryQuantity();
        product.setCurrentQuantity(newQuantity);
        productRepo.save(product);
    }

    @Override
    public void deleteStock(long steId, long prodId) {
        StocksEntry stocksEntry = findStockEntryById(steId);
        Product product = findProductById(prodId);
        updateProductQUantity(product,stocksEntry);
        stockEntryRepo.delete(stocksEntry);
    }


    private Magasin findMagasinById(int magId){return magasinRepo.findById(magId).orElseThrow(() -> new ApiRequestException("Magasin not found"));}
    private StocksEntry findStockEntryById(long stockId){return stockEntryRepo.findById(stockId).orElseThrow(()-> new ApiRequestException("Stock Entry not found"));}

    private Product findProductById(long prodId){return productRepo.findById(prodId).orElseThrow(()-> new ApiRequestException("Product not found"));}

    private void updateProductQUantity(Product product, StocksEntry stocksEntry){
            double newQuantity = product.getCurrentQuantity() - stocksEntry.getSn_EntryQuantity();
            if (newQuantity < 10){
                throw new ApiRequestException("Insufficient product quantity");
            }
            product.setCurrentQuantity(newQuantity);
            productRepo.save(product);
    }



}
