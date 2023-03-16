package  com.gestion_commerciale.gestion_magasin.Specification;


import com.gestion_commerciale.gestion_magasin.Entity.Magasin;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class MagasinSpec {

    public static Specification<Magasin> haslocation(String str_location){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("str_location"),"%"+str_location+"%");
    }

    public static Specification<Magasin> hasManager(String str_manager){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("str_manager"),"%"+str_manager+"%");
    }
}
