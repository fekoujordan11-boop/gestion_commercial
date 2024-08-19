package com.jas.erp.inventory.Mappers;

import com.jas.erp.inventory.Response.StockRemovalResponse;
import com.jas.erp.inventory.Response.StockRemovalUpdateResponse;
import com.jas.erp.inventory.models.StockRemoval;
import com.jas.erp.magasin.Entity.Magasin;
import com.jas.erp.magasin.Response.MagasinResponse;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.produit.Response.ProductStockResponse;
import javax.annotation.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2024-06-21T20:13:39+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.8 (Amazon.com Inc.)"
)
@Component
public class StockRemovalMappersImpl implements StockRemovalMappers {

    @Override
    public StockRemovalResponse mapToEntity(StockRemoval stockRemoval) {
        if ( stockRemoval == null ) {
            return null;
        }

        StockRemovalResponse stockRemovalResponse = new StockRemovalResponse();

        stockRemovalResponse.setOutputDate( stockRemoval.getOutputDate() );
        stockRemovalResponse.setPriceOutput( stockRemoval.getPriceOutput() );
        stockRemovalResponse.setBs_ask_quantity( stockRemoval.getBs_ask_quantity() );
        stockRemovalResponse.setUnitOutPut( stockRemoval.getUnitOutPut() );
        stockRemovalResponse.setMovementType( stockRemoval.getMovementType() );
        stockRemovalResponse.setMagasin( magasinToMagasinResponse( stockRemoval.getMagasin() ) );
        stockRemovalResponse.setProducts( productToProductStockResponse( stockRemoval.getProducts() ) );
        stockRemovalResponse.setRM_id( stockRemoval.getRM_id() );

        return stockRemovalResponse;
    }

    @Override
    public StockRemovalUpdateResponse mapToUpdate(StockRemoval stockRemoval, Magasin magasin, Product product) {
        if ( stockRemoval == null && magasin == null && product == null ) {
            return null;
        }

        StockRemovalUpdateResponse stockRemovalUpdateResponse = new StockRemovalUpdateResponse();

        if ( stockRemoval != null ) {
            stockRemovalUpdateResponse.setRM_id( stockRemoval.getRM_id() );
            stockRemovalUpdateResponse.setOutputDate( stockRemoval.getOutputDate() );
            stockRemovalUpdateResponse.setPriceOutput( stockRemoval.getPriceOutput() );
            stockRemovalUpdateResponse.setBs_ask_quantity( stockRemoval.getBs_ask_quantity() );
            stockRemovalUpdateResponse.setUnitOutPut( stockRemoval.getUnitOutPut() );
            stockRemovalUpdateResponse.setMovementType( stockRemoval.getMovementType() );
            stockRemovalUpdateResponse.setMagasin( magasinToMagasinResponse( stockRemoval.getMagasin() ) );
            stockRemovalUpdateResponse.setProducts( productToProductStockResponse( stockRemoval.getProducts() ) );
        }

        return stockRemovalUpdateResponse;
    }

    @Override
    public StockRemovalResponse mapTogetByid(StockRemoval stockRemoval) {
        if ( stockRemoval == null ) {
            return null;
        }

        StockRemovalResponse stockRemovalResponse = new StockRemovalResponse();

        stockRemovalResponse.setOutputDate( stockRemoval.getOutputDate() );
        stockRemovalResponse.setPriceOutput( stockRemoval.getPriceOutput() );
        stockRemovalResponse.setBs_ask_quantity( stockRemoval.getBs_ask_quantity() );
        stockRemovalResponse.setUnitOutPut( stockRemoval.getUnitOutPut() );
        stockRemovalResponse.setMovementType( stockRemoval.getMovementType() );
        stockRemovalResponse.setMagasin( magasinToMagasinResponse( stockRemoval.getMagasin() ) );
        stockRemovalResponse.setProducts( productToProductStockResponse( stockRemoval.getProducts() ) );
        stockRemovalResponse.setRM_id( stockRemoval.getRM_id() );

        return stockRemovalResponse;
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
}
