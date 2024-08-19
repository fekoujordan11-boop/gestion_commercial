package com.jas.erp.inventory.Response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.jas.erp.inventory.Enums.StockMovementType;
import com.jas.erp.magasin.Response.MagasinResponse;
import com.jas.erp.produit.Response.ProductStockResponse;

import java.sql.Date;

public class StockRemovalUpdateResponse {

    private Long RM_id;
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date outputDate;
    private double priceOutput;
    private double bs_ask_quantity;
    private double unitOutPut;
    private StockMovementType movementType;
    private MagasinResponse magasin;
    private ProductStockResponse products;

    public StockRemovalUpdateResponse() {
    }

    public StockRemovalUpdateResponse(Long RM_id, Date outputDate, double priceOutput, double bs_ask_quantity, double unitOutPut, StockMovementType movementType, MagasinResponse magasin, ProductStockResponse products) {
        this.RM_id = RM_id;
        this.outputDate = outputDate;
        this.priceOutput = priceOutput;
        this.bs_ask_quantity = bs_ask_quantity;
        this.unitOutPut = unitOutPut;
        this.movementType = movementType;
        this.magasin = magasin;
        this.products = products;
    }

    public Long getRM_id() {
        return RM_id;
    }

    public void setRM_id(Long RM_id) {
        this.RM_id = RM_id;
    }

    public Date getOutputDate() {
        return outputDate;
    }

    public void setOutputDate(Date outputDate) {
        this.outputDate = outputDate;
    }

    public double getPriceOutput() {
        return priceOutput;
    }

    public void setPriceOutput(double priceOutput) {
        this.priceOutput = priceOutput;
    }

    public double getBs_ask_quantity() {
        return bs_ask_quantity;
    }

    public void setBs_ask_quantity(double bs_ask_quantity) {
        this.bs_ask_quantity = bs_ask_quantity;
    }

    public double getUnitOutPut() {
        return unitOutPut;
    }

    public void setUnitOutPut(double unitOutPut) {
        this.unitOutPut = unitOutPut;
    }

    public StockMovementType getMovementType() {
        return movementType;
    }

    public void setMovementType(StockMovementType movementType) {
        this.movementType = movementType;
    }

    public MagasinResponse getMagasin() {
        return magasin;
    }

    public void setMagasin(MagasinResponse magasin) {
        this.magasin = magasin;
    }

    public ProductStockResponse getProducts() {
        return products;
    }

    public void setProducts(ProductStockResponse products) {
        this.products = products;
    }
}
