package com.gestion_commerciale.gestion_commande.Specification;



import com.gestion_commerciale.gestion_commande.Models.Commande;
import org.springframework.data.jpa.domain.Specification;


import java.util.Date;

public class CommandeSpec {

    public static Specification<Commande> hasObject(String ord_object){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("ord_object"),"%"+ord_object+"%");
    }

    public static Specification<Commande> hasReference(String ord_reference){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("ord_reference"),"%"+ord_reference+"%");
    }

    public static Specification<Commande> hasTypeOrder(String ord_typeorder){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("ord_typeorder"),"%"+ord_typeorder+"%");
    }

    public static Specification<Commande> hasOrderCategory(Date ord_ordercategory){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("ord_ordercategory"),"%"+ord_ordercategory+"%");
    }
}
