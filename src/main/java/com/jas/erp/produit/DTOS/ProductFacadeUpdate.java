package com.jas.erp.produit.DTOS;

import com.jas.erp.produit.Models.Category;
import com.jas.erp.produit.Models.Unit;

public class ProductFacadeUpdate {
    private Long pro_id;
    private int stock_minimum;
    private String description;
    private String designation;
    private double currentQuantity;
    private Double unitPrice;
    private Double purchasePrice;
    private Double wholeSalePrice;
    private Double sellingPrice;
    private Category category;
    private ProductStatus productStatus;
    private Unit unit;


    public ProductFacadeUpdate(Long pro_id, int stock_minimum, String description, String designation, double currentQuantity, Double unitPrice, Double purchasePrice, Double wholeSalePrice, Double sellingPrice, Category category, ProductStatus productStatus, Unit unit) {
        this.pro_id = pro_id;
        this.stock_minimum = stock_minimum;
        this.description = description;
        this.designation = designation;
        this.currentQuantity = currentQuantity;
        this.unitPrice = unitPrice;
        this.purchasePrice = purchasePrice;
        this.wholeSalePrice = wholeSalePrice;
        this.sellingPrice = sellingPrice;
        this.category = category;
        this.productStatus = productStatus;
        this.unit = unit;
    }

    public ProductStatus getProductStatus() {
        return productStatus;
    }

    public void setProductStatus(ProductStatus productStatus) {
        this.productStatus = productStatus;
    }

    public Unit getUnit() {
        return unit;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public ProductFacadeUpdate() {

    }

    public int getStock_minimum() {
        return stock_minimum;
    }

    public void setStock_minimum(int stock_minimum) {
        this.stock_minimum = stock_minimum;
    }

    public Long getPro_id() {
        return pro_id;
    }

    public void setPro_id(Long pro_id) {
        this.pro_id = pro_id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public double getCurrentQuantity() {
        return currentQuantity;
    }

    public void setCurrentQuantity(double currentQuantity) {
        this.currentQuantity = currentQuantity;
    }

    public Double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(Double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Double getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(Double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    public Double getWholeSalePrice() {
        return wholeSalePrice;
    }

    public void setWholeSalePrice(Double wholeSalePrice) {
        this.wholeSalePrice = wholeSalePrice;
    }

    public Double getSellingPrice() {
        return sellingPrice;
    }

    public void setSellingPrice(Double sellingPrice) {
        this.sellingPrice = sellingPrice;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}
