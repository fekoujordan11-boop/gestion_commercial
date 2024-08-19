package com.jas.erp.produit.Response;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Date;


public class CategoryResponse {

    private Long cat_id;
    private String cid;
    @CreationTimestamp
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date createDate;
    private String description;

    public String getDescription() {
        return description;
    }
    public Long getCat_id() {
        return cat_id;
    }

    public void setCat_id(Long cat_id) {
        this.cat_id = cat_id;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @UpdateTimestamp
    private Date lastUpdate;
    private String name;

    public CategoryResponse() {}

    public CategoryResponse(Long cat_id, String cid, Date createDate, String description, Date lastUpdate, String name) {
        this.cat_id = cat_id;
        this.cid = cid;
        this.createDate = createDate;
        this.description = description;
        this.lastUpdate = lastUpdate;
        this.name = name;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public void setLastUpdate(Date lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCid() {
        return cid;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public Date getLastUpdate() {
        return lastUpdate;
    }

    public String getName() {
        return name;
    }
}
