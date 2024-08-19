package com.jas.erp.produit.Response;

import com.jas.erp.produit.Models.Category;
import com.jas.erp.produit.Models.Unit;

import java.util.HashSet;
import java.util.Set;

public class ProductResponse {

    private long pro_id;
    private String description;
    private String designation;
    private double currentQuantity;
    private Double unitPrice;
    private Double purchasePrice;
    private Double wholeSalePrice;
    private Double sellingPrice;
    private Set<FileDataResponse> mediaList= new HashSet<>();
    private Category category;
    private Unit unit;

    public ProductResponse(Category category) {
        this.category = category;
    }
    public ProductResponse(Unit unit){this.unit= unit;}

    public ProductResponse(long pro_id, String description, String designation, double currentQuantity, Double unitPrice, Double purchasePrice, Double wholeSalePrice, Double sellingPrice, Set<FileDataResponse> mediaList, Category category, Unit unit) {
        this.pro_id = pro_id;
        this.description = description;
        this.designation = designation;
        this.currentQuantity = currentQuantity;
        this.unitPrice = unitPrice;
        this.purchasePrice = purchasePrice;
        this.wholeSalePrice = wholeSalePrice;
        this.sellingPrice = sellingPrice;
        this.mediaList = mediaList;
        this.category = category;
        this.unit = unit;
    }

    public ProductResponse() {

    }
    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Unit getUnit() {
        return unit;
    }

    public void setUnit(Unit unit) {
        this.unit = unit;
    }

    public long getPro_id() {
        return pro_id;
    }

    public void setPro_id(long pro_id) {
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

    public Set<FileDataResponse> getMediaList() {
        return mediaList;
    }

    public void setMediaList(Set<FileDataResponse> mediaList) {
        this.mediaList = mediaList;
    }

}
