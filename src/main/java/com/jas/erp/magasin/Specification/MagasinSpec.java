package com.jas.erp.magasin.Specification;


import com.jas.erp.magasin.Entity.Magasin;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class MagasinSpec {

    public static Specification<Magasin> hasLocation(String location){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("location"),"%"+location+"%");
    }

    public static Specification<Magasin> hasManager(String manager){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("manager"),"%"+manager+"%");
    }
}
