package com.jas.erp.tierce.Response;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.jas.erp.tierce.Enums.CompanyCategory;
import com.jas.erp.tierce.Enums.CompanyType;
import com.jas.erp.tierce.Enums.Devise;
import com.jas.erp.tierce.Enums.Regime;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.sql.Date;

public class MoralPersonResponseUpdate {

    private long id;
    private String taxPayerNumber;
    private String socialReason;
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date creationDate;
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date lastUpdateDate;
    private String logo;
    private String nui;
    private String tradeRegister;
    private double tva;
    private String website;
    private String  description;
    @Enumerated(EnumType.STRING)
    private Devise devise;
    @Enumerated(EnumType.STRING)
    private CompanyCategory companyCategory;
    @Enumerated(EnumType.STRING)
    private CompanyType companyType;
    @Enumerated(EnumType.STRING)
    private Regime regime;

    public MoralPersonResponseUpdate() {
    }

    public MoralPersonResponseUpdate(long id, String taxPayerNumber, String socialReason, Date creationDate, Date lastUpdateDate, String logo, String nui, String tradeRegister, double tva, String website, String description, Devise devise, CompanyCategory companyCategory, CompanyType companyType, Regime regime) {
        this.id = id;
        this.taxPayerNumber = taxPayerNumber;
        this.socialReason = socialReason;
        this.creationDate = creationDate;
        this.lastUpdateDate = lastUpdateDate;
        this.logo = logo;
        this.nui = nui;
        this.tradeRegister = tradeRegister;
        this.tva = tva;
        this.website = website;
        this.description = description;
        this.devise = devise;
        this.companyCategory = companyCategory;
        this.companyType = companyType;
        this.regime = regime;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTaxPayerNumber() {
        return taxPayerNumber;
    }

    public void setTaxPayerNumber(String taxPayerNumber) {
        this.taxPayerNumber = taxPayerNumber;
    }

    public String getSocialReason() {
        return socialReason;
    }

    public void setSocialReason(String socialReason) {
        this.socialReason = socialReason;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public Date getLastUpdateDate() {
        return lastUpdateDate;
    }

    public void setLastUpdateDate(Date lastUpdateDate) {
        this.lastUpdateDate = lastUpdateDate;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getNui() {
        return nui;
    }

    public void setNui(String nui) {
        this.nui = nui;
    }

    public String getTradeRegister() {
        return tradeRegister;
    }

    public void setTradeRegister(String tradeRegister) {
        this.tradeRegister = tradeRegister;
    }

    public double getTva() {
        return tva;
    }

    public void setTva(double tva) {
        this.tva = tva;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Devise getDevise() {
        return devise;
    }

    public void setDevise(Devise devise) {
        this.devise = devise;
    }

    public CompanyCategory getCompanyCategory() {
        return companyCategory;
    }

    public void setCompanyCategory(CompanyCategory companyCategory) {
        this.companyCategory = companyCategory;
    }

    public CompanyType getCompanyType() {
        return companyType;
    }

    public void setCompanyType(CompanyType companyType) {
        this.companyType = companyType;
    }

    public Regime getRegime() {
        return regime;
    }

    public void setRegime(Regime regime) {
        this.regime = regime;
    }
}
