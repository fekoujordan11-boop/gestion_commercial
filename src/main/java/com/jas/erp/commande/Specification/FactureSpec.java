package com.jas.erp.commande.Specification;

import com.jas.erp.commande.Models.Facture;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;


import java.util.Date;

@Component
public class FactureSpec {

    public static Specification<Facture> hasTypeInvoice(String typeInvoice){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("typeInvoice"),"%"+typeInvoice+"%");
    }

    public static Specification<Facture> hasReference(String reference){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("reference"),"%"+reference+"%");
    }

     public static Specification<Facture> hasSupplierRef(String supplierRef){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("supplierRef"),"%"+supplierRef+"%");
    }

    public static Specification<Facture> hasRegisterDate(Date registeredDate){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("registeredDate"),"%"+registeredDate+"%");
    }

    public static Specification<Facture> hasValidationDate(Date validationDate){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("validationDate"),"%"+validationDate+"%");
    }


}
