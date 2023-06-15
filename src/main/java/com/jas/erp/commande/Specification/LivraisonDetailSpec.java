package com.jas.erp.commande.Specification;


import com.jas.erp.commande.Models.LivraisonDetails;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class LivraisonDetailSpec {


    public static Specification<LivraisonDetails> hasProductDesignation(String productDesignation){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("productDesignation"),"%"+productDesignation+"%");
    }

    public static Specification<LivraisonDetails> hasUnitOrder(String unitOrder){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("unitOrder"),"%"+unitOrder+"%");
    }

     public static Specification<LivraisonDetails> hasUnitSupply(String unitSupply){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("unitSupply"),"%"+unitSupply+"%");
    }

}
