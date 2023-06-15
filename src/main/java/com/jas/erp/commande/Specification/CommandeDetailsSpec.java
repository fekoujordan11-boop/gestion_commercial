package com.jas.erp.commande.Specification;


import com.jas.erp.commande.Models.CommandeDetails;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class CommandeDetailsSpec {

    public static Specification<CommandeDetails> hasReference(String reference){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("reference"),"%"+reference+"%");
    }

    public static Specification<CommandeDetails> hasProductName(String productDesignation){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("productDesignation"),"%"+productDesignation+"%");
    }
}
