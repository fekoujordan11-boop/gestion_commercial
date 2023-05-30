package com.jas.erp.tierce.Specification;

import com.jas.erp.commande.Models.CommandeDetails;
import com.jas.erp.produit.Models.Product;
import com.jas.erp.tierce.model.Person;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;


public class PersonSpec {

    public static Specification<Person> getSpec(String name, String pseudo, String description) {
        return ((root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (name != null && !(name.isEmpty()))
                predicates.add(criteriaBuilder.equal(root.get("mark"), name));
            if(pseudo!= null && !(pseudo.isEmpty()))
                predicates.add(criteriaBuilder.equal(root.get("designation"),name));
            if(description!= null && !(description.isEmpty()))
                predicates.add(criteriaBuilder.equal(root.get("reference"),description));
            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        });
    }

    public static Specification<Person> hasName(String name){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("name"),"%"+name+"%");
    }

    public static Specification<Person> hasPseudo(String pseudo){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("pseudo"),"%"+pseudo+"%");
    }
}
