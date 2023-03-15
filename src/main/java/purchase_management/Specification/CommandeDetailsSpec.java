package purchase_management.Specification;


import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;
import purchase_management.Models.CommandeDetails;

@Component
public class CommandeDetailsSpec {

    public static Specification<CommandeDetails> hasReference(String ood_reference){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("ood_reference"),"%"+ood_reference+"%");
    }

    public static Specification<CommandeDetails> hasProductName(String ood_productdesignation){
        return (root, query, criteriaBuilder) -> criteriaBuilder.like(root.get("ood_productdesignation"),"%"+ood_productdesignation+"%");
    }
}
