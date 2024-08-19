package com.jas.erp.tierce.Response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.jas.erp.tierce.Enums.Statuts;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.sql.Date;

public class EmployeeUpdateResponse {

    private long id;
    @JsonFormat( pattern = "dd-MM-yyyy")
    private Date birthday;
    private String function;
    private double monthSalary;
    private double netSalary;
    private String quality;
    private String service;
    private String socialNumber;
    @Enumerated(EnumType.STRING)
    private Statuts status;

    public EmployeeUpdateResponse() {
    }

    public EmployeeUpdateResponse(long id, Date birthday, String function, double monthSalary, double netSalary, String quality, String service, String socialNumber, Statuts status) {
        this.id = id;
        this.birthday = birthday;
        this.function = function;
        this.monthSalary = monthSalary;
        this.netSalary = netSalary;
        this.quality = quality;
        this.service = service;
        this.socialNumber = socialNumber;
        this.status = status;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Date getBirthday() {
        return birthday;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public String getFunction() {
        return function;
    }

    public void setFunction(String function) {
        this.function = function;
    }

    public double getMonthSalary() {
        return monthSalary;
    }

    public void setMonthSalary(double monthSalary) {
        this.monthSalary = monthSalary;
    }

    public double getNetSalary() {
        return netSalary;
    }

    public void setNetSalary(double netSalary) {
        this.netSalary = netSalary;
    }

    public String getQuality() {
        return quality;
    }

    public void setQuality(String quality) {
        this.quality = quality;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public String getSocialNumber() {
        return socialNumber;
    }

    public void setSocialNumber(String socialNumber) {
        this.socialNumber = socialNumber;
    }

    public Statuts getStatus() {
        return status;
    }

    public void setStatus(Statuts status) {
        this.status = status;
    }
}
