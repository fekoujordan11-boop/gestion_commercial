package com.jas.erp.tierce.Response;

import com.jas.erp.tierce.Enums.Statuts;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

public class SalesRepresentativesResponseUpdate {

    private long id;
    private float commissionRate;
    private String description;
    private String idCardFile;
    private String reference;
    @Enumerated(EnumType.STRING)
    private Statuts status;

    public SalesRepresentativesResponseUpdate() {
    }

    public SalesRepresentativesResponseUpdate(long id, float commissionRate, String description, String idCardFile, String reference, Statuts status) {
        this.id = id;
        this.commissionRate = commissionRate;
        this.description = description;
        this.idCardFile = idCardFile;
        this.reference = reference;
        this.status = status;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public float getCommissionRate() {
        return commissionRate;
    }

    public void setCommissionRate(float commissionRate) {
        this.commissionRate = commissionRate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getIdCardFile() {
        return idCardFile;
    }

    public void setIdCardFile(String idCardFile) {
        this.idCardFile = idCardFile;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public Statuts getStatus() {
        return status;
    }

    public void setStatus(Statuts status) {
        this.status = status;
    }
}
