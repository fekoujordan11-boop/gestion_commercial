package com.gestion_commerciale.gestion_commande.Specification;


import com.gestion_commerciale.gestion_commande.Models.LivraisonDetails;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class LivraisonDetailSpec {


    public static Specification<LivraisonDetails> hasProductDesignation(String dld_productdesignation){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("dld_productdesignation"),"%"+dld_productdesignation+"%");
    }

    public static Specification<LivraisonDetails> hasUnitOrder(String dld_unitorder){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("dld_unitorder"),"%"+dld_unitorder+"%");
    }

     public static Specification<LivraisonDetails> hasUnitSupply(String dld_unitsupply){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("dld_unitsupply"),"%"+dld_unitsupply+"%");
    }

}
