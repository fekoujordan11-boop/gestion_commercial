package com.jas.erp.commande.Specification;



import com.jas.erp.commande.Models.Commande;
import org.springframework.data.jpa.domain.Specification;


import java.util.Date;

public class CommandeSpec {

    public static Specification<Commande> hasObject(String object){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("object"),"%"+object+"%");
    }

    public static Specification<Commande> hasReference(String reference){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("reference"),"%"+reference+"%");
    }

    public static Specification<Commande> hasTypeOrder(String typeOrder){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("typeOrder"),"%"+typeOrder+"%");
    }

    public static Specification<Commande> hasOrderCategory(String orderCategory){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("orderCategory"),"%"+orderCategory+"%");
    }
}
