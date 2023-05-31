package com.jas.erp.commande.Specification;

import com.jas.erp.commande.Models.Facture;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;


import java.util.Date;

@Component
public class FactureSpec {

    public static Specification<Facture> hasTypeInvoice(String inv_TypeInvoice){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("inv_TypeInvoice"),"%"+inv_TypeInvoice+"%");
    }

    public static Specification<Facture> hasReference(String inv_reference){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("inv_reference"),"%"+inv_reference+"%");
    }

     public static Specification<Facture> hasSupplierRef(String inv_SupplierRef){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("inv_SupplierRef"),"%"+inv_SupplierRef+"%");
    }

    public static Specification<Facture> hasRegisterDate(Date inv_RegisteredDate){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("inv_RegisteredDate"),"%"+inv_RegisteredDate+"%");
    }

    public static Specification<Facture> hasValidationDate(Date inv_ValidationDate){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("inv_ValidationDate"),"%"+inv_ValidationDate+"%");
    }


}
