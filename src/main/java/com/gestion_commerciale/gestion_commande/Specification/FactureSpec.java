package com.gestion_commerciale.gestion_commande.Specification;

import com.gestion_commerciale.gestion_commande.Models.Facture;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;


import java.util.Date;

@Component
public class FactureSpec {

    public static Specification<Facture> hasTypeInvoice(String inv_typeinvoice){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("inv_typeinvoice"),"%"+inv_typeinvoice+"%");
    }

    public static Specification<Facture> hasReference(String inv_reference){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("inv_reference"),"%"+inv_reference+"%");
    }

     public static Specification<Facture> hasSupplierRef(String inv_supplierref){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("supplierref"),"%"+inv_supplierref+"%");
    }

    public static Specification<Facture> hasRegisterDate(Date inv_registereddate){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("inv_registereddate"),"%"+inv_registereddate+"%");
    }

    public static Specification<Facture> hasValidationDate(Date inv_validationdate){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("inv_validationdate"),"%"+inv_validationdate+"%");
    }


}
