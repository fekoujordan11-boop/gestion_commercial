package com.jas.erp.inventory.Mappers;

import com.jas.erp.inventory.Response.StockEntryResponse;
import com.jas.erp.inventory.Response.StockEntryUpdateResponse;
import com.jas.erp.inventory.models.StocksEntry;
import com.jas.erp.magasin.Entity.Magasin;
import com.jas.erp.magasin.Response.MagasinResponse;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Response.ProductStockResponse;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2024-06-21T20:13:36+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.8 (Amazon.com Inc.)"
)
@Component
public class StockEntryMappersImpl implements StockEntryMappers {

    @Override
    public StockEntryResponse mapTOEntity(StocksEntry stocksEntry) {
        if ( stocksEntry == null ) {
            return null;
        }

        StockEntryResponse stockEntryResponse = new StockEntryResponse();

        stockEntryResponse.setEntryDate( stocksEntry.getEntryDate() );
        stockEntryResponse.setSn_EntryQuantity( (int) stocksEntry.getSn_EntryQuantity() );
        stockEntryResponse.setTotalAmount( stocksEntry.getTotalAmount() );
        stockEntryResponse.setType( stocksEntry.getType() );
        stockEntryResponse.setProducts( productToProductStockResponse( stocksEntry.getProducts() ) );
        stockEntryResponse.setMagasin( magasinToMagasinResponse( stocksEntry.getMagasin() ) );
        stockEntryResponse.setEN_id( stocksEntry.getEN_id() );

        return stockEntryResponse;
    }

    @Override
    public StockEntryResponse mapToGetbyId(StocksEntry stocksEntry) {
        if ( stocksEntry == null ) {
            return null;
        }

        StockEntryResponse stockEntryResponse = new StockEntryResponse();

        stockEntryResponse.setEntryDate( stocksEntry.getEntryDate() );
        stockEntryResponse.setSn_EntryQuantity( (int) stocksEntry.getSn_EntryQuantity() );
        stockEntryResponse.setTotalAmount( stocksEntry.getTotalAmount() );
        stockEntryResponse.setType( stocksEntry.getType() );
        stockEntryResponse.setProducts( productToProductStockResponse( stocksEntry.getProducts() ) );
        stockEntryResponse.setMagasin( magasinToMagasinResponse( stocksEntry.getMagasin() ) );
        stockEntryResponse.setEN_id( stocksEntry.getEN_id() );

        return stockEntryResponse;
    }

    @Override
    public StockEntryUpdateResponse mapToUpdate(StocksEntry stocksEntry, Magasin magasin, Product product) {
        if ( stocksEntry == null && magasin == null && product == null ) {
            return null;
        }

        StockEntryUpdateResponse stockEntryUpdateResponse = new StockEntryUpdateResponse();

        if ( stocksEntry != null ) {
            stockEntryUpdateResponse.setEN_id( stocksEntry.getEN_id() );
            stockEntryUpdateResponse.setEntryDate( stocksEntry.getEntryDate() );
            stockEntryUpdateResponse.setSn_EntryQuantity( (int) stocksEntry.getSn_EntryQuantity() );
            stockEntryUpdateResponse.setTotalAmount( stocksEntry.getTotalAmount() );
            stockEntryUpdateResponse.setType( stocksEntry.getType() );
            stockEntryUpdateResponse.setProducts( productToProductStockResponse( stocksEntry.getProducts() ) );
            stockEntryUpdateResponse.setMagasin( magasinToMagasinResponse( stocksEntry.getMagasin() ) );
        }

        return stockEntryUpdateResponse;
    }

    protected ProductStockResponse productToProductStockResponse(Product product) {
        if ( product == null ) {
            return null;
        }

        ProductStockResponse productStockResponse = new ProductStockResponse();

        productStockResponse.setPro_id( product.getPro_id() );
        productStockResponse.setDescription( product.getDescription() );
        productStockResponse.setDesignation( product.getDesignation() );
        productStockResponse.setCurrentQuantity( product.getCurrentQuantity() );
        productStockResponse.setUnitPrice( product.getUnitPrice() );
        productStockResponse.setPurchasePrice( product.getPurchasePrice() );
        productStockResponse.setWholeSalePrice( product.getWholeSalePrice() );
        productStockResponse.setSellingPrice( product.getSellingPrice() );

        return productStockResponse;
    }

    protected MagasinResponse magasinToMagasinResponse(Magasin magasin) {
        if ( magasin == null ) {
            return null;
        }

        MagasinResponse magasinResponse = new MagasinResponse();

        magasinResponse.setCode( magasin.getCode() );
        magasinResponse.setNom( magasin.getNom() );
        magasinResponse.setManager( magasin.getManager() );
        magasinResponse.setLocation( magasin.getLocation() );
        magasinResponse.setDateCreation( magasin.getDateCreation() );
        magasinResponse.setLastUpdate( magasin.getLastUpdate() );
        magasinResponse.setId( magasin.getId() );

        return magasinResponse;
    }
}
