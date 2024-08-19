package com.jas.erp.magasin.Response;

import java.util.Date;

public class MagasinUpdateResponse {

    private int id;
    private String code;
    private String nom;
    private String manager;
    private String location;
    private Date dateCreation;
    private Date lastUpdate;

    public MagasinUpdateResponse() {
    }

    public MagasinUpdateResponse(int id, String code, String nom, String manager, String location, Date dateCreation, Date lastUpdate) {
        this.id = id;
        this.code = code;
        this.nom = nom;
        this.manager = manager;
        this.location = location;
        this.dateCreation = dateCreation;
        this.lastUpdate = lastUpdate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getManager() {
        return manager;
    }

    public void setManager(String manager) {
        this.manager = manager;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Date getDateCreation() {
        return dateCreation;
    }

    public void setDateCreation(Date dateCreation) {
        this.dateCreation = dateCreation;
    }

    public Date getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(Date lastUpdate) {
        this.lastUpdate = lastUpdate;
    }
}
