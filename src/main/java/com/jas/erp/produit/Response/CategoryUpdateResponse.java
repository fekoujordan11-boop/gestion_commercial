package com.jas.erp.produit.Response;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.sql.Date;


public class CategoryUpdateResponse {

    private String cid;
    @CreationTimestamp
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date createDate;
    @UpdateTimestamp
    private Date lastUpdate;
    private String name;



    public CategoryUpdateResponse() {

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
