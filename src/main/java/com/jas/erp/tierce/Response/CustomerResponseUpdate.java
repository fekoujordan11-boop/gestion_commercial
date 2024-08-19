package com.jas.erp.tierce.Response;


import com.jas.erp.tierce.Enums.DefaultPerson;
import com.jas.erp.tierce.Enums.Statuts;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;

public class CustomerResponseUpdate {

    private long id ;
    @Enumerated(EnumType.STRING)
    private DefaultPerson isDefault;
    @Enumerated(EnumType.STRING)
    private Statuts status;
    private MoralPersonResponseUpdate moralPersonResponseUpdate;

    public CustomerResponseUpdate() {
    }

    public CustomerResponseUpdate(long id, DefaultPerson isDefault, Statuts status, MoralPersonResponseUpdate moralPersonResponseUpdate) {
        this.id = id;
        this.isDefault = isDefault;
        this.status = status;
        this.moralPersonResponseUpdate = moralPersonResponseUpdate;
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

    public MoralPersonResponseUpdate getMoralPersonResponseUpdate() {
        return moralPersonResponseUpdate;
    }

    public void setMoralPersonResponseUpdate(MoralPersonResponseUpdate moralPersonResponseUpdate) {
        this.moralPersonResponseUpdate = moralPersonResponseUpdate;
    }
}
