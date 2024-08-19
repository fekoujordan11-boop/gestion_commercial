package com.jas.erp.tierce.Response;

import com.jas.erp.tierce.Enums.TypePerson;
import com.jas.erp.tierce.Enums.Statuts;

import java.util.Date;

public class PersonUpdateResponse {

    private long id;
    private String  bankAccountNumber;
    private String bankName ;
    private String description;
    private String gender;
    private Date idCardDeliveranceDate;
    private String idCardDumber;
    private Date creationDate;
    private Date lastUpdate;
    private String lastName;
    private String firstName;
    private Statuts status;
    private TypePerson typePerson;

    public PersonUpdateResponse(long id, String bankAccountNumber, String bankName, String description, String gender, Date idCardDeliveranceDate, String idCardDumber, Date creationDate, Date lastUpdate, String lastName, String firstName, Statuts status, TypePerson typePerson) {
        this.id = id;
        this.bankAccountNumber = bankAccountNumber;
        this.bankName = bankName;
        this.description = description;
        this.gender = gender;
        this.idCardDeliveranceDate = idCardDeliveranceDate;
        this.idCardDumber = idCardDumber;
        this.creationDate = creationDate;
        this.lastUpdate = lastUpdate;
        this.lastName = lastName;
        this.firstName = firstName;
        this.status = status;
        this.typePerson = typePerson;
    }

    public PersonUpdateResponse() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getBankAccountNumber() {
        return bankAccountNumber;
    }

    public void setBankAccountNumber(String bankAccountNumber) {
        this.bankAccountNumber = bankAccountNumber;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Date getIdCardDeliveranceDate() {
        return idCardDeliveranceDate;
    }

    public void setIdCardDeliveranceDate(Date idCardDeliveranceDate) {
        this.idCardDeliveranceDate = idCardDeliveranceDate;
    }

    public String getIdCardDumber() {
        return idCardDumber;
    }

    public void setIdCardDumber(String idCardDumber) {
        this.idCardDumber = idCardDumber;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(Date creationDate) {
        this.creationDate = creationDate;
    }

    public Date getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(Date lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public Statuts getStatus() {
        return status;
    }

    public void setStatus(Statuts status) {
        this.status = status;
    }

    public TypePerson getRoles() {
        return typePerson;
    }

    public void setRoles(TypePerson typePerson) {
        this.typePerson = typePerson;
    }
}
