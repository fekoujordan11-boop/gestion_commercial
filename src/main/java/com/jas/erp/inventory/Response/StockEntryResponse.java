package com.jas.erp.inventory.Response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.jas.erp.inventory.Enums.StockType;
import com.jas.erp.magasin.Response.MagasinResponse;
import com.jas.erp.produit.Response.ProductStockResponse;

import java.sql.Date;

public class StockEntryResponse {

    private Long EN_id;
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date entryDate;
    private int sn_EntryQuantity;
//    private double entryUnitPrice;
//    private int stockMinimum;
//    private int stockMaximum;
//    private String reference;
    private double totalAmount;
    private StockType type;

    private ProductStockResponse products;

    private MagasinResponse magasin;

    public StockEntryResponse() {
    }

    public StockEntryResponse(Long EN_id, Date entryDate, int sn_EntryQuantity, double totalAmount, StockType type, ProductStockResponse products, MagasinResponse magasin) {
        this.EN_id = EN_id;
        this.entryDate = entryDate;
        this.sn_EntryQuantity = sn_EntryQuantity;
        this.totalAmount = totalAmount;
        this.type = type;
        this.products = products;
        this.magasin = magasin;
    }

    public Date getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(Date entryDate) {
        this.entryDate = entryDate;
    }

    public int getSn_EntryQuantity() {
        return sn_EntryQuantity;
    }

    public void setSn_EntryQuantity(int sn_EntryQuantity) {
        this.sn_EntryQuantity = sn_EntryQuantity;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public StockType getType() {
        return type;
    }

    public void setType(StockType type) {
        this.type = type;
    }

    public ProductStockResponse getProducts() {
        return products;
    }

    public void setProducts(ProductStockResponse products) {
        this.products = products;
    }

    public MagasinResponse getMagasin() {
        return magasin;
    }

    public void setMagasin(MagasinResponse magasin) {
        this.magasin = magasin;
    }

    public Long getEN_id() {
        return EN_id;
    }

    public void setEN_id(Long EN_id) {
        this.EN_id = EN_id;
    }
}
