package com.jas.erp.magasin.Specification;


import com.jas.erp.magasin.Entity.Section;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class SectionSpec {

    public static Specification<Section> hasDescription(String description){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("description"),"%"+description+"%");
    }

    public static Specification<Section> hasManager(String manager){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("manager"),"%"+manager+"%");
    }
}
