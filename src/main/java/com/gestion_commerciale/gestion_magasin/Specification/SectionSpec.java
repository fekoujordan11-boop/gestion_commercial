package  com.gestion_commerciale.gestion_magasin.Specification;


import com.gestion_commerciale.gestion_magasin.Entity.Section;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class SectionSpec {

    public static Specification<Section> hasDescription(String sec_description){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("sec_description"),"%"+sec_description+"%");
    }

    public static Specification<Section> hasManager(String sec_manager){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("sec_manager"),"%"+sec_manager+"%");
    }
}
