package com.jas.erp.commande.Specification;



import com.jas.erp.commande.Models.Commande;
import org.springframework.data.jpa.domain.Specification;


import java.util.Date;

public class CommandeSpec {

    public static Specification<Commande> hasObject(String ord_object){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("ord_object"),"%"+ord_object+"%");
    }

    public static Specification<Commande> hasReference(String ord_reference){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("ord_reference"),"%"+ord_reference+"%");
    }

    public static Specification<Commande> hasTypeOrder(String ord_TypeOrder){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("ord_TypeOrder"),"%"+ord_TypeOrder+"%");
    }

    public static Specification<Commande> hasOrderCategory(String ord_OrderCategory){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("ord_ord_OrderCategory"),"%"+ord_OrderCategory+"%");
    }
}
