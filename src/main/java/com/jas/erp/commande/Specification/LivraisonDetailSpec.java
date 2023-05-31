package com.jas.erp.commande.Specification;


import com.jas.erp.commande.Models.LivraisonDetails;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class LivraisonDetailSpec {


    public static Specification<LivraisonDetails> hasProductDesignation(String dld_productDesignation){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("dld_productDesignation"),"%"+dld_productDesignation+"%");
    }

    public static Specification<LivraisonDetails> hasUnitOrder(String dld_unitOrder){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("dld_unitOrder"),"%"+dld_unitOrder+"%");
    }

     public static Specification<LivraisonDetails> hasUnitSupply(String dld_unitSupply){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("dld_unitSupply"),"%"+dld_unitSupply+"%");
    }

}
