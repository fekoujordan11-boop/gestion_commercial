package com.jas.erp.commande.Specification;


import com.jas.erp.commande.Models.CommandeDetails;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class CommandeDetailsSpec {

    public static Specification<CommandeDetails> hasReference(String ood_reference){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("ood_reference"),"%"+ood_reference+"%");
    }

    public static Specification<CommandeDetails> hasProductName(String ood_productDesignation){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("ood_productDesignation"),"%"+ood_productDesignation+"%");
    }
}
