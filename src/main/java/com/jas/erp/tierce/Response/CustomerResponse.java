package com.jas.erp.tierce.Response;

import com.jas.erp.tierce.Enums.DefaultPerson;
import com.jas.erp.tierce.Enums.Statuts;
import com.jas.erp.tierce.model.MoralPerson;

import javax.persistence.*;

public class CustomerResponse {

    private long id ;
    @Enumerated(EnumType.STRING)
    private DefaultPerson isDefault;
    @Enumerated(EnumType.STRING)
    private Statuts status;
    private MoralPerson moralPersonResponse;

    public CustomerResponse() {
    }

    public CustomerResponse(long id, DefaultPerson isDefault, Statuts status, MoralPerson moralPersonResponse) {
        this.id = id;
        this.isDefault = isDefault;
        this.status = status;
        this.moralPersonResponse = moralPersonResponse;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public DefaultPerson getIsDefault() {
        return isDefault;
    }

    public void setIsDefault(DefaultPerson isDefault) {
        this.isDefault = isDefault;
    }

    public Statuts getStatus() {
        return status;
    }

    public void setStatus(Statuts status) {
        this.status = status;
    }

    public MoralPerson getMoralPersonResponse() {
        return moralPersonResponse;
    }

    public void setMoralPersonResponse(MoralPerson moralPersonResponse) {
        this.moralPersonResponse = moralPersonResponse;
    }
}
